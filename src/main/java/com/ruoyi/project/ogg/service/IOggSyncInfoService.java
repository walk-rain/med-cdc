package com.ruoyi.project.ogg.service;

import java.util.List;
import com.ruoyi.project.ogg.domain.OggSyncInfo;

/**
 * ogg部署信息Service接口
 *
 * @author ruoyi
 * @date 2024-03-29
 */
public interface IOggSyncInfoService
{
  /**
   * 查询ogg部署信息
   *
   * @param id ogg部署信息主键
   * @return ogg部署信息
   */
  public OggSyncInfo selectOggSyncInfoById(Long id);

  /**
   * 查询ogg部署信息列表
   *
   * @param oggSyncInfo ogg部署信息
   * @return ogg部署信息集合
   */
  public List<OggSyncInfo> selectOggSyncInfoList(OggSyncInfo oggSyncInfo);

  /**
   * 新增ogg部署信息
   *
   * @param oggSyncInfo ogg部署信息
   * @return 结果
   */
  public int insertOggSyncInfo(OggSyncInfo oggSyncInfo);

  /**
   * 修改ogg部署信息
   *
   * @param oggSyncInfo ogg部署信息
   * @return 结果
   */
  public int updateOggSyncInfo(OggSyncInfo oggSyncInfo);

  /**
   * 批量删除ogg部署信息
   *
   * @param ids 需要删除的ogg部署信息主键集合
   * @return 结果
   */
  public int deleteOggSyncInfoByIds(Long[] ids);

  /**
   * 删除ogg部署信息信息
   *
   * @param id ogg部署信息主键
   * @return 结果
   */
  public int deleteOggSyncInfoById(Long id);
}
