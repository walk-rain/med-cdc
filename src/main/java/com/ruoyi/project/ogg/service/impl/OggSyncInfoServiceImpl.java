package com.ruoyi.project.ogg.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.ogg.mapper.OggSyncInfoMapper;
import com.ruoyi.project.ogg.domain.OggSyncInfo;
import com.ruoyi.project.ogg.service.IOggSyncInfoService;

/**
 * ogg部署信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-03-29
 */
@Service
public class OggSyncInfoServiceImpl implements IOggSyncInfoService
{
  @Autowired
  private OggSyncInfoMapper oggSyncInfoMapper;

  /**
   * 查询ogg部署信息
   *
   * @param id ogg部署信息主键
   * @return ogg部署信息
   */
  @Override
  public OggSyncInfo selectOggSyncInfoById(Long id)
  {
    return oggSyncInfoMapper.selectOggSyncInfoById(id);
  }

  /**
   * 查询ogg部署信息列表
   *
   * @param oggSyncInfo ogg部署信息
   * @return ogg部署信息
   */
  @Override
  public List<OggSyncInfo> selectOggSyncInfoList(OggSyncInfo oggSyncInfo)
  {
    return oggSyncInfoMapper.selectOggSyncInfoList(oggSyncInfo);
  }

  /**
   * 新增ogg部署信息
   *
   * @param oggSyncInfo ogg部署信息
   * @return 结果
   */
  @Override
  public int insertOggSyncInfo(OggSyncInfo oggSyncInfo)
  {
    oggSyncInfo.setCreateTime(DateUtils.getNowDate());
    return oggSyncInfoMapper.insertOggSyncInfo(oggSyncInfo);
  }

  /**
   * 修改ogg部署信息
   *
   * @param oggSyncInfo ogg部署信息
   * @return 结果
   */
  @Override
  public int updateOggSyncInfo(OggSyncInfo oggSyncInfo)
  {
    oggSyncInfo.setUpdateTime(DateUtils.getNowDate());
    return oggSyncInfoMapper.updateOggSyncInfo(oggSyncInfo);
  }

  /**
   * 批量删除ogg部署信息
   *
   * @param ids 需要删除的ogg部署信息主键
   * @return 结果
   */
  @Override
  public int deleteOggSyncInfoByIds(Long[] ids)
  {
    return oggSyncInfoMapper.deleteOggSyncInfoByIds(ids);
  }

  /**
   * 删除ogg部署信息信息
   *
   * @param id ogg部署信息主键
   * @return 结果
   */
  @Override
  public int deleteOggSyncInfoById(Long id)
  {
    return oggSyncInfoMapper.deleteOggSyncInfoById(id);
  }
}
