package com.ruoyi.project.dqc.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.framework.aspectj.lang.annotation.DataSource;
import com.ruoyi.framework.aspectj.lang.enums.DataSourceType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dqc.mapper.DqcTaskLogMapper;
import com.ruoyi.project.dqc.domain.DqcTaskLog;
import com.ruoyi.project.dqc.service.IDqcTaskLogService;

/**
 * 数据质量-任务执行记录Service业务层处理
 *
 * @author ruoyi
 * @date 2023-09-17
 */
@Service
@DataSource(value = DataSourceType.DQC)
public class DqcTaskLogServiceImpl implements IDqcTaskLogService
{
    @Autowired
    private DqcTaskLogMapper dqcTaskLogMapper;

    /**
     * 查询数据质量-任务执行记录
     *
     * @param id 数据质量-任务执行记录主键
     * @return 数据质量-任务执行记录
     */
    @Override
    public DqcTaskLog selectDqcTaskLogById(Long id)
    {
        return dqcTaskLogMapper.selectDqcTaskLogById(id);
    }

    /**
     * 查询数据质量-任务执行记录列表
     *
     * @param dqcTaskLog 数据质量-任务执行记录
     * @return 数据质量-任务执行记录
     */
    @Override
    public List<DqcTaskLog> selectDqcTaskLogList(DqcTaskLog dqcTaskLog)
    {
        return dqcTaskLogMapper.selectDqcTaskLogList(dqcTaskLog);
    }

    /**
     * 新增数据质量-任务执行记录
     *
     * @param dqcTaskLog 数据质量-任务执行记录
     * @return 结果
     */
    @Override
    public int insertDqcTaskLog(DqcTaskLog dqcTaskLog)
    {
        dqcTaskLog.setCreateTime(DateUtils.getNowDate());
        return dqcTaskLogMapper.insertDqcTaskLog(dqcTaskLog);
    }

    /**
     * 修改数据质量-任务执行记录
     *
     * @param dqcTaskLog 数据质量-任务执行记录
     * @return 结果
     */
    @Override
    public int updateDqcTaskLog(DqcTaskLog dqcTaskLog)
    {
        dqcTaskLog.setUpdateTime(DateUtils.getNowDate());
        return dqcTaskLogMapper.updateDqcTaskLog(dqcTaskLog);
    }

    /**
     * 批量删除数据质量-任务执行记录
     *
     * @param ids 需要删除的数据质量-任务执行记录主键
     * @return 结果
     */
    @Override
    public int deleteDqcTaskLogByIds(Long[] ids)
    {
        return dqcTaskLogMapper.deleteDqcTaskLogByIds(ids);
    }

    /**
     * 删除数据质量-任务执行记录信息
     *
     * @param id 数据质量-任务执行记录主键
     * @return 结果
     */
    @Override
    public int deleteDqcTaskLogById(Long id)
    {
        return dqcTaskLogMapper.deleteDqcTaskLogById(id);
    }
}