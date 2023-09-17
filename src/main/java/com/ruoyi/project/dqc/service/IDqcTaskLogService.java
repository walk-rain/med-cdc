package com.ruoyi.project.dqc.service;

import java.util.List;
import com.ruoyi.project.dqc.domain.DqcTaskLog;

/**
 * 数据质量-任务执行记录Service接口
 *
 * @author ruoyi
 * @date 2023-09-17
 */
public interface IDqcTaskLogService
{
    /**
     * 查询数据质量-任务执行记录
     *
     * @param id 数据质量-任务执行记录主键
     * @return 数据质量-任务执行记录
     */
    public DqcTaskLog selectDqcTaskLogById(Long id);

    /**
     * 查询数据质量-任务执行记录列表
     *
     * @param dqcTaskLog 数据质量-任务执行记录
     * @return 数据质量-任务执行记录集合
     */
    public List<DqcTaskLog> selectDqcTaskLogList(DqcTaskLog dqcTaskLog);

    /**
     * 新增数据质量-任务执行记录
     *
     * @param dqcTaskLog 数据质量-任务执行记录
     * @return 结果
     */
    public int insertDqcTaskLog(DqcTaskLog dqcTaskLog);

    /**
     * 修改数据质量-任务执行记录
     *
     * @param dqcTaskLog 数据质量-任务执行记录
     * @return 结果
     */
    public int updateDqcTaskLog(DqcTaskLog dqcTaskLog);

    /**
     * 批量删除数据质量-任务执行记录
     *
     * @param ids 需要删除的数据质量-任务执行记录主键集合
     * @return 结果
     */
    public int deleteDqcTaskLogByIds(Long[] ids);

    /**
     * 删除数据质量-任务执行记录信息
     *
     * @param id 数据质量-任务执行记录主键
     * @return 结果
     */
    public int deleteDqcTaskLogById(Long id);
}