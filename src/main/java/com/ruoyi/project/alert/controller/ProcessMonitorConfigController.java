package com.ruoyi.project.alert.controller;

import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.project.system.domain.SysUser;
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
import com.ruoyi.project.alert.domain.ProcessMonitorConfig;
import com.ruoyi.project.alert.service.IProcessMonitorConfigService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 进程监控配置Controller
 *
 * @author ruoyi
 * @date 2024-04-03
 */
@RestController
@RequestMapping("/alert/config")
public class ProcessMonitorConfigController extends BaseController
{
  @Autowired
  private IProcessMonitorConfigService processMonitorConfigService;

  /**
   * 查询进程监控配置列表
   */
  @PreAuthorize("@ss.hasPermi('alert:config:list')")
  @GetMapping("/list")
  public TableDataInfo list(ProcessMonitorConfig processMonitorConfig)
  {
    startPage();
    List<ProcessMonitorConfig> list = processMonitorConfigService.selectProcessMonitorConfigList(processMonitorConfig);
    return getDataTable(list);
  }

  /**
   * 导出进程监控配置列表
   */
  @PreAuthorize("@ss.hasPermi('alert:config:export')")
  @Log(title = "进程监控配置", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, ProcessMonitorConfig processMonitorConfig)
  {
    List<ProcessMonitorConfig> list = processMonitorConfigService.selectProcessMonitorConfigList(processMonitorConfig);
    ExcelUtil<ProcessMonitorConfig> util = new ExcelUtil<ProcessMonitorConfig>(ProcessMonitorConfig.class);
    util.exportExcel(response, list, "进程监控配置数据");
  }

  /**
   * 获取进程监控配置详细信息
   */
  @PreAuthorize("@ss.hasPermi('alert:config:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(processMonitorConfigService.selectProcessMonitorConfigById(id));
  }

  /**
   * 新增进程监控配置
   */
  @PreAuthorize("@ss.hasPermi('alert:config:add')")
  @Log(title = "进程监控配置", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody ProcessMonitorConfig processMonitorConfig)
  {
    return toAjax(processMonitorConfigService.insertProcessMonitorConfig(processMonitorConfig));
  }

  /**
   * 修改进程监控配置
   */
  @PreAuthorize("@ss.hasPermi('alert:config:edit')")
  @Log(title = "进程监控配置", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody ProcessMonitorConfig processMonitorConfig)
  {
    return toAjax(processMonitorConfigService.updateProcessMonitorConfig(processMonitorConfig));
  }

  /**
   * 删除进程监控配置
   */
  @PreAuthorize("@ss.hasPermi('alert:config:remove')")
  @Log(title = "进程监控配置", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(processMonitorConfigService.deleteProcessMonitorConfigByIds(ids));
  }

  /**
   * 状态修改
   */
  @PreAuthorize("@ss.hasPermi('alert:config:edit')")
  @Log(title = "进程监控配置", businessType = BusinessType.UPDATE)
  @PutMapping("/changeStatus")
  public AjaxResult changeStatus(@RequestBody ProcessMonitorConfig processMonitorConfig)
  {
    processMonitorConfig.setUpdateTime(new Date());
    if (processMonitorConfig.getId() != null) {
      return toAjax(processMonitorConfigService.updateAlertStatus(processMonitorConfig));
    } else {
      return toAjax(processMonitorConfigService.insertProcessMonitorConfig(processMonitorConfig));
    }
  }
}

