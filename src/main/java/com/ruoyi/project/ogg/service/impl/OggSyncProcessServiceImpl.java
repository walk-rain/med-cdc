package com.ruoyi.project.ogg.service.impl;

import java.sql.Connection;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.alert.mapper.ProcessMonitorConfigMapper;
import com.ruoyi.project.database.ConnectionManager;
import com.ruoyi.project.database.DatabaseConfig;
import com.ruoyi.project.dbz.domain.McDatabase;
import com.ruoyi.project.dbz.mapper.McDatabaseMapper;
import com.ruoyi.project.ogg.api.CheckPoint;
import com.ruoyi.project.ogg.api.OGGMonitorAPI;
import com.ruoyi.project.ogg.domain.OggSyncInfo;
import com.ruoyi.project.ogg.domain.OggSyncProcessDeleteParam;
import com.ruoyi.project.ogg.mapper.OggSyncInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.ogg.mapper.OggSyncProcessMapper;
import com.ruoyi.project.ogg.domain.OggSyncProcess;
import com.ruoyi.project.ogg.service.IOggSyncProcessService;

/**
 * ogg同步进程Service业务层处理
 *
 * @author ruoyi
 * @date 2024-03-30
 */
@Service
public class OggSyncProcessServiceImpl implements IOggSyncProcessService
{
  @Autowired
  private OggSyncProcessMapper oggSyncProcessMapper;

  @Autowired
  private ProcessMonitorConfigMapper processMonitorConfigMapper;

  @Autowired
  private OggSyncInfoMapper oggSyncInfoMapper;

  @Autowired
  private McDatabaseMapper mcDatabaseMapper;

  /**
   * 查询ogg同步进程
   *
   * @param id ogg同步进程主键
   * @return ogg同步进程
   */
  @Override
  public OggSyncProcess selectOggSyncProcessById(Long id)
  {
    return oggSyncProcessMapper.selectOggSyncProcessById(id);
  }

  /**
   * 查询ogg同步进程列表
   *
   * @param oggSyncProcess ogg同步进程
   * @return ogg同步进程
   */
  @Override
  public List<OggSyncProcess> selectOggSyncProcessList(OggSyncProcess oggSyncProcess)
  {
    return oggSyncProcessMapper.selectOggSyncProcessList(oggSyncProcess);
  }

  /**
   * 新增ogg同步进程
   *
   * @param oggSyncProcess ogg同步进程
   * @return 结果
   */
  @Override
  public int insertOggSyncProcess(OggSyncProcess oggSyncProcess)
  {
    oggSyncProcess.setCreateTime(DateUtils.getNowDate());
    return oggSyncProcessMapper.insertOggSyncProcess(oggSyncProcess);
  }

  /**
   * 修改ogg同步进程
   *
   * @param oggSyncProcess ogg同步进程
   * @return 结果
   */
  @Override
  public int updateOggSyncProcess(OggSyncProcess oggSyncProcess)
  {
    oggSyncProcess.setUpdateTime(DateUtils.getNowDate());
    return oggSyncProcessMapper.updateOggSyncProcess(oggSyncProcess);
  }

  /**
   * 批量删除ogg同步进程
   *
   * @param ids 需要删除的ogg同步进程主键
   * @return 结果
   */
  @Override
  public int deleteOggSyncProcessByIds(Long[] ids)
  {
    return oggSyncProcessMapper.deleteOggSyncProcessByIds(ids);
  }

  /**
   * 删除ogg同步进程信息
   *
   * @param id ogg同步进程主键
   * @return 结果
   */
  @Override
  public int deleteOggSyncProcessById(Long id)
  {
    return oggSyncProcessMapper.deleteOggSyncProcessById(id);
  }

  @Override
  public int deleteOggSyncProcessExcept(OggSyncProcessDeleteParam param) {
    return oggSyncProcessMapper.deleteOggSyncProcessExcept(param);
  }

  @Override
  public void modifyOggSyncProcess(Long id) {
    if (id == null) {
      modifyProcess();
    } else {
      modifyProcess(id);
    }
  }

  @Override
  public void modifyProcess() {
    List<OggSyncInfo> oggSyncInfos = oggSyncInfoMapper.selectOggSyncInfoList(null);
    for (OggSyncInfo sync : oggSyncInfos) {
      modifyProcess(sync.getId());
    }
  }

  @Override
  public Integer[] selectOggSyncProcessIdsByName(OggSyncProcessDeleteParam param) {
    return oggSyncProcessMapper.selectOggSyncProcessIdsByName(param);
  }

  public void modifyProcess(Long syncInfoId) {
    OggSyncInfo sync = oggSyncInfoMapper.selectOggSyncInfoById(syncInfoId);
    Long databaseId = sync.getDatabaseId();
    McDatabase mcDatabase = mcDatabaseMapper.selectMcDatabaseById(databaseId);

    DatabaseConfig config = new DatabaseConfig();
    config.setDriverClassName(mcDatabase.getJdbcDriver());
    config.setJdbcUrl(mcDatabase.getJdbcUrl());
    config.setUsername(mcDatabase.getUsername());
    config.setPassword(mcDatabase.getPassword());

    Connection connection = ConnectionManager.getConnection(config, 2);

    OGGMonitorAPI api = new OGGMonitorAPI();
    List<CheckPoint> checkpoints = api.getCheckpoints(connection, sync.getCheckpointTableName());

    OggSyncProcessDeleteParam deleteParam = new OggSyncProcessDeleteParam();
    deleteParam.setSyncInfoId(syncInfoId);
    Set<String> processNames = new HashSet<>();
    for (CheckPoint cp : checkpoints) {
      OggSyncProcess process = new OggSyncProcess();
      process.setOggSyncInfoId(syncInfoId);
      process.setProcessName(cp.getGroupName());
      process.setBizDesc(cp.getBizDesc());
      long auditTS = 0;
      try {
        if (cp.getAuditTS()!=null) {
          auditTS = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(cp.getAuditTS()).getTime();
        }
      } catch (ParseException ignored) {
      }
      if (auditTS > 0) {
        process.setAuditTime(new Date(auditTS));
      }
      process.setLastSyncTime(cp.getLastUpdateTS());

      OggSyncProcess param = new OggSyncProcess();
      param.setProcessName(cp.getGroupName());
      param.setOggSyncInfoId(syncInfoId);
      List<OggSyncProcess> tmpProcess = oggSyncProcessMapper.selectOggSyncProcessList(param);
      if (tmpProcess==null || tmpProcess.isEmpty()) {
        process.setCreateTime(new Date());
        oggSyncProcessMapper.insertOggSyncProcess(process);
      } else {
        process.setUpdateTime(new Date());
        process.setId(tmpProcess.stream().findFirst().get().getId());
        oggSyncProcessMapper.updateOggSyncProcess(process);
      }
      processNames.add(cp.getGroupName());
    }
    deleteParam.setProcessNames(processNames.toArray(new String[0]));
    if (!processNames.isEmpty()) {
      Integer[] processIds = selectOggSyncProcessIdsByName(deleteParam);
      if (processIds.length > 0) {
        processMonitorConfigMapper.deleteProcessMonitorConfigByOgg(processIds);
      }
      oggSyncProcessMapper.deleteOggSyncProcessExcept(deleteParam);
    }
    ConnectionManager.releaseConnection(connection);
  }

}
