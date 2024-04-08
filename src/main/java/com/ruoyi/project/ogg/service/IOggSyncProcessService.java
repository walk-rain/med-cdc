package com.ruoyi.project.ogg.service;

import java.util.List;
import com.ruoyi.project.ogg.domain.OggSyncProcess;
import com.ruoyi.project.ogg.domain.OggSyncProcessDeleteParam;

/**
 * ogg同步进程Service接口
 *
 * @author ruoyi
 * @date 2024-03-30
 */
public interface IOggSyncProcessService
{
  /**
   * 查询ogg同步进程
   *
   * @param id ogg同步进程主键
   * @return ogg同步进程
   */
  public OggSyncProcess selectOggSyncProcessById(Long id);

  /**
   * 查询ogg同步进程列表
   *
   * @param oggSyncProcess ogg同步进程
   * @return ogg同步进程集合
   */
  public List<OggSyncProcess> selectOggSyncProcessList(OggSyncProcess oggSyncProcess);

  /**
   * 新增ogg同步进程
   *
   * @param oggSyncProcess ogg同步进程
   * @return 结果
   */
  public int insertOggSyncProcess(OggSyncProcess oggSyncProcess);

  /**
   * 修改ogg同步进程
   *
   * @param oggSyncProcess ogg同步进程
   * @return 结果
   */
  public int updateOggSyncProcess(OggSyncProcess oggSyncProcess);

  /**
   * 批量删除ogg同步进程
   *
   * @param ids 需要删除的ogg同步进程主键集合
   * @return 结果
   */
  public int deleteOggSyncProcessByIds(Long[] ids);

  /**
   * 删除ogg同步进程信息
   *
   * @param id ogg同步进程主键
   * @return 结果
   */
  public int deleteOggSyncProcessById(Long id);

  public int deleteOggSyncProcessExcept(OggSyncProcessDeleteParam param);

  public void modifyOggSyncProcess(Long id);

  public void modifyProcess();

  public Integer[] selectOggSyncProcessIdsByName(OggSyncProcessDeleteParam param);
}

