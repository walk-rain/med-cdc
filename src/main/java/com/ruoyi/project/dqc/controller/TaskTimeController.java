package com.ruoyi.project.dqc.controller;

import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.page.TableDataInfo;
import com.ruoyi.project.dqc.domain.Request;
import com.ruoyi.project.dqc.domain.TaskTimePerBatch;
import com.ruoyi.project.dqc.domain.TaskTimePerType;
import com.ruoyi.project.dqc.service.ITaskTimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dqc")
public class TaskTimeController extends BaseController {
    @Autowired
    private ITaskTimeService taskTimeService;

    @PreAuthorize("@ss.hasPermi('dqc:list')")
    @GetMapping("/getTaskTime")
    public TableDataInfo getTaskTimeByType(Request request) {
        List<TaskTimePerBatch> list = taskTimeService.getTaskTimeByType(request.getTaskMode(), request.getTaskType());
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('dqc:list')")
    @GetMapping("/getTaskTimePerTypeList")
    public TableDataInfo getTaskTimePerTypeList(Request request) {
        List<TaskTimePerType> list = taskTimeService.getTaskTimePerTypeList(request.getTaskMode());
        return getDataTable(list);
    }

}
