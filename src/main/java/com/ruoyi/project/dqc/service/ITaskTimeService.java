package com.ruoyi.project.dqc.service;

import com.ruoyi.project.dqc.domain.TaskTimePerBatch;

import java.util.List;

public interface ITaskTimeService {
    public List<TaskTimePerBatch> getTaskTimeByType(String taskMode, String taskType);
}
