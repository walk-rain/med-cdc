package com.ruoyi.project.dbz.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.project.dbz.api.RemoteServerManager;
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
import com.ruoyi.project.dbz.domain.DbzServer;
import com.ruoyi.project.dbz.service.IDbzServerService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 服务器信息Controller
 *
 * @author ruoyi
 * @date 2024-09-24
 */
@RestController
@RequestMapping("/dbz/server")
public class DbzServerController extends BaseController
{
  @Autowired
  private IDbzServerService dbzServerService;

  /**
   * 查询服务器信息列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:server:list')")
  @GetMapping("/list")
  public TableDataInfo list(DbzServer dbzServer)
  {
    startPage();
    List<DbzServer> list = dbzServerService.selectDbzServerList(dbzServer);
    return getDataTable(list);
  }

  /**
   * 导出服务器信息列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:server:export')")
  @Log(title = "服务器信息", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, DbzServer dbzServer)
  {
    List<DbzServer> list = dbzServerService.selectDbzServerList(dbzServer);
    ExcelUtil<DbzServer> util = new ExcelUtil<DbzServer>(DbzServer.class);
    util.exportExcel(response, list, "服务器信息数据");
  }

  /**
   * 获取服务器信息详细信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:server:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(dbzServerService.selectDbzServerById(id));
  }

  /**
   * 新增服务器信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:server:add')")
  @Log(title = "服务器信息", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody DbzServer dbzServer)
  {
    return toAjax(dbzServerService.insertDbzServer(dbzServer));
  }

  /**
   * 修改服务器信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:server:edit')")
  @Log(title = "服务器信息", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody DbzServer dbzServer)
  {
    return toAjax(dbzServerService.updateDbzServer(dbzServer));
  }

  /**
   * 删除服务器信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:server:remove')")
  @Log(title = "服务器信息", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(dbzServerService.deleteDbzServerByIds(ids));
  }

  @PreAuthorize("@ss.hasPermi('dbz:server:list')")
  @GetMapping("/testLogin")
  public AjaxResult testLogin(DbzServer dbzServer)
  {
    if ("linux".equalsIgnoreCase(dbzServer.getType())) {
      return success(new RemoteServerManager(dbzServer).testConnection());
    } else {
      return success(false);
    }
  }

  @PreAuthorize("@ss.hasPermi('dbz:server:query')")
  @GetMapping(value = "/filesystem/{id}")
  public AjaxResult getFileSystemInfo(@PathVariable("id") Long id)
  {
    return success(dbzServerService.getFileSystemInfos(id));
  }

  @PreAuthorize("@ss.hasPermi('dbz:server:query')")
  @GetMapping(value = "/cpuUsage/{id}")
  public AjaxResult getCpuUsageInfo(@PathVariable("id") Long id)
  {
    return success(dbzServerService.getCpuUsageInfo(id));
  }

  @PreAuthorize("@ss.hasPermi('dbz:server:query')")
  @GetMapping(value = "/memoryUsage/{id}")
  public AjaxResult getMemoryUsageInfo(@PathVariable("id") Long id)
  {
    return success(dbzServerService.getMemoryUsageInfo(id));
  }

}

