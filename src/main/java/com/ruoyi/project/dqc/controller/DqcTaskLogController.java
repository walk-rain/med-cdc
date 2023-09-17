package com.ruoyi.project.dqc.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.framework.aspectj.lang.annotation.Log;
import com.ruoyi.framework.aspectj.lang.enums.BusinessType;
import com.ruoyi.project.dqc.domain.DqcTaskLog;
import com.ruoyi.project.dqc.service.IDqcTaskLogService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 数据质量-任务执行记录Controller
 *
 * @author ruoyi
 * @date 2023-09-17
 */
@RestController
@RequestMapping("/dqc/log")
public class DqcTaskLogController extends BaseController
{
    @Autowired
    private IDqcTaskLogService dqcTaskLogService;

    /**
     * 查询数据质量-任务执行记录列表
     */
    @PreAuthorize("@ss.hasPermi('dqc:log:list')")
    @GetMapping("/list")
    public TableDataInfo list(DqcTaskLog dqcTaskLog)
    {
        startPage();
        List<DqcTaskLog> list = dqcTaskLogService.selectDqcTaskLogList(dqcTaskLog);
        return getDataTable(list);
    }

    /**
     * 导出数据质量-任务执行记录列表
     */
    @PreAuthorize("@ss.hasPermi('dqc:log:export')")
    @Log(title = "数据质量-任务执行记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DqcTaskLog dqcTaskLog)
    {
        List<DqcTaskLog> list = dqcTaskLogService.selectDqcTaskLogList(dqcTaskLog);
        ExcelUtil<DqcTaskLog> util = new ExcelUtil<DqcTaskLog>(DqcTaskLog.class);
        util.exportExcel(response, list, "数据质量-任务执行记录数据");
    }

    /**
     * 获取数据质量-任务执行记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('dqc:log:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(dqcTaskLogService.selectDqcTaskLogById(id));
    }

    /**
     * 新增数据质量-任务执行记录
     */
    @PreAuthorize("@ss.hasPermi('dqc:log:add')")
    @Log(title = "数据质量-任务执行记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DqcTaskLog dqcTaskLog)
    {
        return toAjax(dqcTaskLogService.insertDqcTaskLog(dqcTaskLog));
    }

    /**
     * 修改数据质量-任务执行记录
     */
    @PreAuthorize("@ss.hasPermi('dqc:log:edit')")
    @Log(title = "数据质量-任务执行记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DqcTaskLog dqcTaskLog)
    {
        return toAjax(dqcTaskLogService.updateDqcTaskLog(dqcTaskLog));
    }

    /**
     * 删除数据质量-任务执行记录
     */
    @PreAuthorize("@ss.hasPermi('dqc:log:remove')")
    @Log(title = "数据质量-任务执行记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(dqcTaskLogService.deleteDqcTaskLogByIds(ids));
    }
}