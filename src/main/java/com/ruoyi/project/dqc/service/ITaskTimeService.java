package com.ruoyi.project.dqc.service;

import com.ruoyi.project.dqc.domain.TaskTimePerBatch;
import com.ruoyi.project.dqc.domain.TaskTimePerType;

import java.util.List;

public interface ITaskTimeService {
    public List<TaskTimePerBatch> getTaskTimeByType(String taskMode, String taskType);

    public List<TaskTimePerType> getTaskTimePerTypeList(String taskMode);
}
