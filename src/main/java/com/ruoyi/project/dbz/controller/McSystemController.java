package com.ruoyi.project.dbz.controller;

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
import com.ruoyi.project.dbz.domain.McSystem;
import com.ruoyi.project.dbz.service.IMcSystemService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 系统信息Controller
 *
 * @author ruoyi
 * @date 2023-10-30
 */
@RestController
@RequestMapping("/dbz/system")
public class McSystemController extends BaseController
{
    @Autowired
    private IMcSystemService mcSystemService;

    /**
     * 查询系统信息列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:system:list')")
    @GetMapping("/list")
    public TableDataInfo list(McSystem mcSystem)
    {
        startPage();
        List<McSystem> list = mcSystemService.selectMcSystemList(mcSystem);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('dbz:system:list')")
    @GetMapping("/listAll")
    public AjaxResult listAll(McSystem mcSystem)
    {
        return success(mcSystemService.selectMcSystemList(null));
    }

    /**
     * 导出系统信息列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:system:export')")
    @Log(title = "系统信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, McSystem mcSystem)
    {
        List<McSystem> list = mcSystemService.selectMcSystemList(mcSystem);
        ExcelUtil<McSystem> util = new ExcelUtil<McSystem>(McSystem.class);
        util.exportExcel(response, list, "系统信息数据");
    }

    /**
     * 获取系统信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('dbz:system:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(mcSystemService.selectMcSystemById(id));
    }

    /**
     * 新增系统信息
     */
    @PreAuthorize("@ss.hasPermi('dbz:system:add')")
    @Log(title = "系统信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody McSystem mcSystem)
    {
        return toAjax(mcSystemService.insertMcSystem(mcSystem));
    }

    /**
     * 修改系统信息
     */
    @PreAuthorize("@ss.hasPermi('dbz:system:edit')")
    @Log(title = "系统信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody McSystem mcSystem)
    {
        return toAjax(mcSystemService.updateMcSystem(mcSystem));
    }

    /**
     * 删除系统信息
     */
    @PreAuthorize("@ss.hasPermi('dbz:system:remove')")
    @Log(title = "系统信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mcSystemService.deleteMcSystemByIds(ids));
    }
}
