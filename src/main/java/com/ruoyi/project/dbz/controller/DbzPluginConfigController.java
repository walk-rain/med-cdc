package com.ruoyi.project.dbz.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.framework.aspectj.lang.annotation.Log;
import com.ruoyi.framework.aspectj.lang.enums.BusinessType;
import com.ruoyi.project.dbz.domain.DbzPluginConfig;
import com.ruoyi.project.dbz.service.IDbzPluginConfigService;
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
@RequestMapping("/dbz/plugin_config")
public class DbzPluginConfigController extends BaseController
{
    @Autowired
    private IDbzPluginConfigService dbzPluginConfigService;

    /**
     * 查询同步配置列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:pluginConfig:list')")
    @GetMapping("/list")
    public TableDataInfo list(DbzPluginConfig DbzPluginConfig)
    {
        startPage();
        List<DbzPluginConfig> list = dbzPluginConfigService.selectDbzPluginConfigList(DbzPluginConfig);
        return getDataTable(list);
    }

    /**
     * 导出同步配置列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:pluginConfig:export')")
    @Log(title = "同步配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DbzPluginConfig DbzPluginConfig)
    {
        List<DbzPluginConfig> list = dbzPluginConfigService.selectDbzPluginConfigList(DbzPluginConfig);
        ExcelUtil<DbzPluginConfig> util = new ExcelUtil<DbzPluginConfig>(DbzPluginConfig.class);
        util.exportExcel(response, list, "同步配置数据");
    }

    /**
     * 获取同步配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('dbz:pluginConfig:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(dbzPluginConfigService.selectDbzPluginConfigById(id));
    }

    /**
     * 新增同步配置
     */
    @PreAuthorize("@ss.hasPermi('dbz:pluginConfig:add')")
    @Log(title = "同步配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DbzPluginConfig DbzPluginConfig)
    {
        return toAjax(dbzPluginConfigService.insertDbzPluginConfig(DbzPluginConfig));
    }

    /**
     * 修改同步配置
     */
    @PreAuthorize("@ss.hasPermi('dbz:pluginConfig:edit')")
    @Log(title = "同步配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DbzPluginConfig DbzPluginConfig)
    {
        return toAjax(dbzPluginConfigService.updateDbzPluginConfig(DbzPluginConfig));
    }

    /**
     * 删除同步配置
     */
    @PreAuthorize("@ss.hasPermi('dbz:pluginConfig:remove')")
    @Log(title = "同步配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(dbzPluginConfigService.deleteDbzPluginConfigByIds(ids));
    }

    /**
     * 根据pid查询同步配置列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:pluginConfig:list')")
    @GetMapping("/getByPid/{pid}")
    public TableDataInfo getByPid(@PathVariable("pid") Long pid)
    {
        startPage();
        List<DbzPluginConfig> list = dbzPluginConfigService.selectDbzPluginConfigByPid(pid);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('dbz:pluginConfig:edit')")
    @Log(title = "同步配置", businessType = BusinessType.UPDATE)
    @GetMapping("/pullFromCluster")
    public AjaxResult pullFromCluster(@RequestParam(value = "pluginId", required =true) Long pluginId)
    {
        return toAjax(dbzPluginConfigService.getPluginConfigsFromClusterAndSave(pluginId));
    }
}