package com.ruoyi.project.dqc.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.framework.aspectj.lang.annotation.DataSource;
import com.ruoyi.framework.aspectj.lang.enums.DataSourceType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dqc.mapper.DqcTaskBatchInfoMapper;
import com.ruoyi.project.dqc.domain.DqcTaskBatchInfo;
import com.ruoyi.project.dqc.service.IDqcTaskBatchInfoService;

/**
 * 数据质量-任务执行批次记录Service业务层处理
 *
 * @author ruoyi
 * @date 2023-09-16
 */
@Service
@DataSource(value = DataSourceType.DQC)
public class DqcTaskBatchInfoServiceImpl implements IDqcTaskBatchInfoService
{
    @Autowired
    private DqcTaskBatchInfoMapper dqcTaskBatchInfoMapper;

    /**
     * 查询数据质量-任务执行批次记录
     *
     * @param id 数据质量-任务执行批次记录主键
     * @return 数据质量-任务执行批次记录
     */
    @Override
    public DqcTaskBatchInfo selectDqcTaskBatchInfoById(Long id)
    {
        return dqcTaskBatchInfoMapper.selectDqcTaskBatchInfoById(id);
    }

    /**
     * 查询数据质量-任务执行批次记录列表
     *
     * @param dqcTaskBatchInfo 数据质量-任务执行批次记录
     * @return 数据质量-任务执行批次记录
     */
    @Override
    public List<DqcTaskBatchInfo> selectDqcTaskBatchInfoList(DqcTaskBatchInfo dqcTaskBatchInfo)
    {
        return dqcTaskBatchInfoMapper.selectDqcTaskBatchInfoList(dqcTaskBatchInfo);
    }

    /**
     * 新增数据质量-任务执行批次记录
     *
     * @param dqcTaskBatchInfo 数据质量-任务执行批次记录
     * @return 结果
     */
    @Override
    public int insertDqcTaskBatchInfo(DqcTaskBatchInfo dqcTaskBatchInfo)
    {
        dqcTaskBatchInfo.setCreateTime(DateUtils.getNowDate());
        return dqcTaskBatchInfoMapper.insertDqcTaskBatchInfo(dqcTaskBatchInfo);
    }

    /**
     * 修改数据质量-任务执行批次记录
     *
     * @param dqcTaskBatchInfo 数据质量-任务执行批次记录
     * @return 结果
     */
    @Override
    public int updateDqcTaskBatchInfo(DqcTaskBatchInfo dqcTaskBatchInfo)
    {
        dqcTaskBatchInfo.setUpdateTime(DateUtils.getNowDate());
        return dqcTaskBatchInfoMapper.updateDqcTaskBatchInfo(dqcTaskBatchInfo);
    }

    /**
     * 批量删除数据质量-任务执行批次记录
     *
     * @param ids 需要删除的数据质量-任务执行批次记录主键
     * @return 结果
     */
    @Override
    public int deleteDqcTaskBatchInfoByIds(Long[] ids)
    {
        return dqcTaskBatchInfoMapper.deleteDqcTaskBatchInfoByIds(ids);
    }

    /**
     * 删除数据质量-任务执行批次记录信息
     *
     * @param id 数据质量-任务执行批次记录主键
     * @return 结果
     */
    @Override
    public int deleteDqcTaskBatchInfoById(Long id)
    {
        return dqcTaskBatchInfoMapper.deleteDqcTaskBatchInfoById(id);
    }
}
