package com.ruoyi.project.dqc.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 数据质量-任务执行批次记录对象 dqc_task_batch_info
 *
 * @author ruoyi
 * @date 2023-09-16
 */
public class DqcTaskBatchInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 批次号 */
    @Excel(name = "批次号")
    private String batchNo;

    /** 类型 */
    @Excel(name = "类型")
    private String type;

    /** 时间范围（增量任务时定义） */
    @Excel(name = "时间范围", readConverterExp = "增=量任务时定义")
    private String timeRange;

    /** 任务顺序 */
    @Excel(name = "任务顺序")
    private String taskOrder;

    /** 任务状态，1完成 */
    @Excel(name = "任务状态，1完成")
    private String status;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setBatchNo(String batchNo)
    {
        this.batchNo = batchNo;
    }

    public String getBatchNo()
    {
        return batchNo;
    }
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }
    public void setTimeRange(String timeRange)
    {
        this.timeRange = timeRange;
    }

    public String getTimeRange()
    {
        return timeRange;
    }
    public void setTaskOrder(String taskOrder)
    {
        this.taskOrder = taskOrder;
    }

    public String getTaskOrder()
    {
        return taskOrder;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("batchNo", getBatchNo())
                .append("type", getType())
                .append("timeRange", getTimeRange())
                .append("taskOrder", getTaskOrder())
                .append("status", getStatus())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}