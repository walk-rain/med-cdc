package com.ruoyi.project.dqc.service;

import java.util.List;
import com.ruoyi.project.dqc.domain.DqcTaskBatchInfo;

/**
 * 数据质量-任务执行批次记录Service接口
 *
 * @author ruoyi
 * @date 2023-09-16
 */
public interface IDqcTaskBatchInfoService
{
    /**
     * 查询数据质量-任务执行批次记录
     *
     * @param id 数据质量-任务执行批次记录主键
     * @return 数据质量-任务执行批次记录
     */
    public DqcTaskBatchInfo selectDqcTaskBatchInfoById(Long id);

    /**
     * 查询数据质量-任务执行批次记录列表
     *
     * @param dqcTaskBatchInfo 数据质量-任务执行批次记录
     * @return 数据质量-任务执行批次记录集合
     */
    public List<DqcTaskBatchInfo> selectDqcTaskBatchInfoList(DqcTaskBatchInfo dqcTaskBatchInfo);

    /**
     * 新增数据质量-任务执行批次记录
     *
     * @param dqcTaskBatchInfo 数据质量-任务执行批次记录
     * @return 结果
     */
    public int insertDqcTaskBatchInfo(DqcTaskBatchInfo dqcTaskBatchInfo);

    /**
     * 修改数据质量-任务执行批次记录
     *
     * @param dqcTaskBatchInfo 数据质量-任务执行批次记录
     * @return 结果
     */
    public int updateDqcTaskBatchInfo(DqcTaskBatchInfo dqcTaskBatchInfo);

    /**
     * 批量删除数据质量-任务执行批次记录
     *
     * @param ids 需要删除的数据质量-任务执行批次记录主键集合
     * @return 结果
     */
    public int deleteDqcTaskBatchInfoByIds(Long[] ids);

    /**
     * 删除数据质量-任务执行批次记录信息
     *
     * @param id 数据质量-任务执行批次记录主键
     * @return 结果
     */
    public int deleteDqcTaskBatchInfoById(Long id);
}