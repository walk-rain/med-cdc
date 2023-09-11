package com.ruoyi.project.dqc.service.impl;

import com.ruoyi.project.dqc.domain.TaskTimePerBatch;
import com.ruoyi.project.dqc.domain.TaskTimePerType;
import com.ruoyi.project.dqc.repository.TaskTimeRepository;
import com.ruoyi.project.dqc.service.ITaskTimeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskTimeServiceImpl implements ITaskTimeService {
    @Override
    public List<TaskTimePerBatch> getTaskTimeByType(String taskMode, String taskType) {
        TaskTimeRepository repository = new TaskTimeRepository();
        return repository.getTaskTimeByType(taskMode, taskType);
    }

    @Override
    public List<TaskTimePerType> getTaskTimePerTypeList(String taskMode) {
        TaskTimeRepository repository = new TaskTimeRepository();
        return repository.getTaskTimePerTypeList(taskMode);
    }
}
