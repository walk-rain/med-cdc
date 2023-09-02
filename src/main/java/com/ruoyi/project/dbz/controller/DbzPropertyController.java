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
import com.ruoyi.project.dbz.domain.DbzProperty;
import com.ruoyi.project.dbz.service.IDbzPropertyService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 同步配置Controller
 *
 * @author ruoyi
 * @date 2023-08-26
 */
@RestController
@RequestMapping("/dbz/property")
public class DbzPropertyController extends BaseController
{
    @Autowired
    private IDbzPropertyService dbzPropertyService;

    /**
     * 查询同步配置列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:property:list')")
    @GetMapping("/list")
    public TableDataInfo list(DbzProperty dbzProperty)
    {
        startPage();
        List<DbzProperty> list = dbzPropertyService.selectDbzPropertyList(dbzProperty);
        return getDataTable(list);
    }

    /**
     * 导出同步配置列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:property:export')")
    @Log(title = "同步配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DbzProperty dbzProperty)
    {
        List<DbzProperty> list = dbzPropertyService.selectDbzPropertyList(dbzProperty);
        ExcelUtil<DbzProperty> util = new ExcelUtil<DbzProperty>(DbzProperty.class);
        util.exportExcel(response, list, "同步配置数据");
    }

    /**
     * 获取同步配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('dbz:property:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(dbzPropertyService.selectDbzPropertyById(id));
    }

    /**
     * 新增同步配置
     */
    @PreAuthorize("@ss.hasPermi('dbz:property:add')")
    @Log(title = "同步配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DbzProperty dbzProperty)
    {
        return toAjax(dbzPropertyService.insertDbzProperty(dbzProperty));
    }

    /**
     * 修改同步配置
     */
    @PreAuthorize("@ss.hasPermi('dbz:property:edit')")
    @Log(title = "同步配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DbzProperty dbzProperty)
    {
        return toAjax(dbzPropertyService.updateDbzProperty(dbzProperty));
    }

    /**
     * 删除同步配置
     */
    @PreAuthorize("@ss.hasPermi('dbz:property:remove')")
    @Log(title = "同步配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(dbzPropertyService.deleteDbzPropertyByIds(ids));
    }

    /**
     * 根据pid查询同步配置列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:property:list')")
    @GetMapping("/getByPid/{pid}")
    public TableDataInfo getByPid(@PathVariable("pid") Long pid)
    {
        startPage();
        List<DbzProperty> list = dbzPropertyService.getByPid(pid);
        return getDataTable(list);
    }
}