package com.ruoyi.project.dbz.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.framework.aspectj.lang.annotation.Log;
import com.ruoyi.framework.aspectj.lang.enums.BusinessType;
import com.ruoyi.project.dbz.domain.DbzPlugin;
import com.ruoyi.project.dbz.service.IDbzPluginService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 同步插件Controller
 *
 * @author ruoyi
 * @date 2023-09-02
 */
@RestController
@RequestMapping("/dbz/plugin")
public class DbzPluginController extends BaseController
{
    @Autowired
    private IDbzPluginService dbzPluginService;

    /**
     * 查询同步插件列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:plugin:list')")
    @GetMapping("/list")
    public TableDataInfo list(DbzPlugin dbzPlugin)
    {
        startPage();
        List<DbzPlugin> list = dbzPluginService.selectDbzPluginList(dbzPlugin);
        return getDataTable(list);
    }

    /**
     * 导出同步插件列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:plugin:export')")
    @Log(title = "同步插件", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DbzPlugin dbzPlugin)
    {
        List<DbzPlugin> list = dbzPluginService.selectDbzPluginList(dbzPlugin);
        ExcelUtil<DbzPlugin> util = new ExcelUtil<DbzPlugin>(DbzPlugin.class);
        util.exportExcel(response, list, "同步插件数据");
    }

    /**
     * 获取同步插件详细信息
     */
    @PreAuthorize("@ss.hasPermi('dbz:plugin:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(dbzPluginService.selectDbzPluginById(id));
    }

    /**
     * 新增同步插件
     */
    @PreAuthorize("@ss.hasPermi('dbz:plugin:add')")
    @Log(title = "同步插件", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DbzPlugin dbzPlugin)
    {
        return toAjax(dbzPluginService.insertDbzPlugin(dbzPlugin));
    }

    /**
     * 修改同步插件
     */
    @PreAuthorize("@ss.hasPermi('dbz:plugin:edit')")
    @Log(title = "同步插件", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DbzPlugin dbzPlugin)
    {
        return toAjax(dbzPluginService.updateDbzPlugin(dbzPlugin));
    }

    /**
     * 删除同步插件
     */
    @PreAuthorize("@ss.hasPermi('dbz:plugin:remove')")
    @Log(title = "同步插件", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(dbzPluginService.deleteDbzPluginByIds(ids));
    }

    @PreAuthorize("@ss.hasPermi('dbz:plugin:edit')")
    @Log(title = "同步插件", businessType = BusinessType.UPDATE)
    @GetMapping("/pullFromCluster")
    public AjaxResult pullFromCluster(@RequestParam(value = "clusterId", required =true) Long clusterId)
    {
        return toAjax(dbzPluginService.getPluginsFromClusterAndSave(clusterId));
    }

    @PreAuthorize("@ss.hasPermi('dbz:plugin:query')")
    @GetMapping(value = "/get_by_unique")
    public AjaxResult getPluginByUniqueCols(@RequestParam("clusterId") Long clusterId,
                                            @RequestParam("className") String className,
                                            @RequestParam("type") String type)
    {
        DbzPlugin dbzPlugin = new DbzPlugin();
        dbzPlugin.setClusterId(clusterId);
        dbzPlugin.setClassName(className);
        dbzPlugin.setType(type);
        return success(dbzPluginService.selectDbzPluginByUniqueCols(dbzPlugin));
    }

}