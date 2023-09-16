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
import com.ruoyi.project.dqc.domain.DqcTaskBatchInfo;
import com.ruoyi.project.dqc.service.IDqcTaskBatchInfoService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 数据质量-任务执行批次记录Controller
 *
 * @author ruoyi
 * @date 2023-09-16
 */
@RestController
@RequestMapping("/dqc/batch")
public class DqcTaskBatchInfoController extends BaseController
{
    @Autowired
    private IDqcTaskBatchInfoService dqcTaskBatchInfoService;

    /**
     * 查询数据质量-任务执行批次记录列表
     */
    @PreAuthorize("@ss.hasPermi('dqc:batch:list')")
    @GetMapping("/list")
    public TableDataInfo list(DqcTaskBatchInfo dqcTaskBatchInfo)
    {
        startPage();
        List<DqcTaskBatchInfo> list = dqcTaskBatchInfoService.selectDqcTaskBatchInfoList(dqcTaskBatchInfo);
        return getDataTable(list);
    }

    /**
     * 导出数据质量-任务执行批次记录列表
     */
    @PreAuthorize("@ss.hasPermi('dqc:batch:export')")
    @Log(title = "数据质量-任务执行批次记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DqcTaskBatchInfo dqcTaskBatchInfo)
    {
        List<DqcTaskBatchInfo> list = dqcTaskBatchInfoService.selectDqcTaskBatchInfoList(dqcTaskBatchInfo);
        ExcelUtil<DqcTaskBatchInfo> util = new ExcelUtil<DqcTaskBatchInfo>(DqcTaskBatchInfo.class);
        util.exportExcel(response, list, "数据质量-任务执行批次记录数据");
    }

    /**
     * 获取数据质量-任务执行批次记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('dqc:batch:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(dqcTaskBatchInfoService.selectDqcTaskBatchInfoById(id));
    }

    /**
     * 新增数据质量-任务执行批次记录
     */
    @PreAuthorize("@ss.hasPermi('dqc:batch:add')")
    @Log(title = "数据质量-任务执行批次记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DqcTaskBatchInfo dqcTaskBatchInfo)
    {
        return toAjax(dqcTaskBatchInfoService.insertDqcTaskBatchInfo(dqcTaskBatchInfo));
    }

    /**
     * 修改数据质量-任务执行批次记录
     */
    @PreAuthorize("@ss.hasPermi('dqc:batch:edit')")
    @Log(title = "数据质量-任务执行批次记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DqcTaskBatchInfo dqcTaskBatchInfo)
    {
        return toAjax(dqcTaskBatchInfoService.updateDqcTaskBatchInfo(dqcTaskBatchInfo));
    }

    /**
     * 删除数据质量-任务执行批次记录
     */
    @PreAuthorize("@ss.hasPermi('dqc:batch:remove')")
    @Log(title = "数据质量-任务执行批次记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(dqcTaskBatchInfoService.deleteDqcTaskBatchInfoByIds(ids));
    }
}
