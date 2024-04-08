package com.ruoyi.project.ogg.mapper;

import java.util.List;
import com.ruoyi.project.ogg.domain.OggSyncProcess;
import com.ruoyi.project.ogg.domain.OggSyncProcessDeleteParam;

/**
 * ogg同步进程Mapper接口
 *
 * @author ruoyi
 * @date 2024-03-30
 */
public interface OggSyncProcessMapper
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
   * 删除ogg同步进程
   *
   * @param id ogg同步进程主键
   * @return 结果
   */
  public int deleteOggSyncProcessById(Long id);

  /**
   * 批量删除ogg同步进程
   *
   * @param ids 需要删除的数据主键集合
   * @return 结果
   */
  public int deleteOggSyncProcessByIds(Long[] ids);

  public int deleteOggSyncProcessExcept(OggSyncProcessDeleteParam param);

  public Integer[] selectOggSyncProcessIdsByName(OggSyncProcessDeleteParam param);
}
