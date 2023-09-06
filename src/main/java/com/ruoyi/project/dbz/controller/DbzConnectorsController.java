package com.ruoyi.project.dbz.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.project.dbz.domain.Status;
import com.ruoyi.project.dbz.service.KafkaConnectService;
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
import com.ruoyi.project.dbz.domain.DbzConnectors;
import com.ruoyi.project.dbz.service.IDbzConnectorsService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 同步进程Controller
 *
 * @author ruoyi
 * @date 2023-08-03
 */
@RestController
@RequestMapping("/dbz/connectors")
public class DbzConnectorsController extends BaseController
{
  @Autowired
  private IDbzConnectorsService dbzConnectorsService;

  /**
   * 查询同步进程列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:connectors:list')")
  @GetMapping("/list")
  public TableDataInfo list(DbzConnectors dbzConnectors)
  {
    getAllConnectors();
    startPage();
    List<DbzConnectors> list = dbzConnectorsService.selectDbzConnectorsList(dbzConnectors);
    return getDataTable(list);
  }

  /**
   * 导出同步进程列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:connectors:export')")
  @Log(title = "同步进程", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, DbzConnectors dbzConnectors)
  {
    List<DbzConnectors> list = dbzConnectorsService.selectDbzConnectorsList(dbzConnectors);
    ExcelUtil<DbzConnectors> util = new ExcelUtil<DbzConnectors>(DbzConnectors.class);
    util.exportExcel(response, list, "同步进程数据");
  }

  /**
   * 获取同步进程详细信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:connectors:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(dbzConnectorsService.selectDbzConnectorsById(id));
  }

  /**
   * 新增同步进程
   */
  @PreAuthorize("@ss.hasPermi('dbz:connectors:add')")
  @Log(title = "同步进程", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody DbzConnectors dbzConnectors)
  {
    return toAjax(dbzConnectorsService.insertDbzConnectors(dbzConnectors));
  }

  /**
   * 修改同步进程
   */
  @PreAuthorize("@ss.hasPermi('dbz:connectors:edit')")
  @Log(title = "同步进程", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody DbzConnectors dbzConnectors)
  {
    return toAjax(dbzConnectorsService.updateDbzConnectors(dbzConnectors));
  }

  /**
   * 删除同步进程
   */
  @PreAuthorize("@ss.hasPermi('dbz:connectors:remove')")
  @Log(title = "同步进程", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(dbzConnectorsService.deleteDbzConnectorsByIds(ids));
  }

  private void getAllConnectors() {
    KafkaConnectService service = new KafkaConnectService();
    List<Status> allConnectorStatus = service.getAllConnectorStatus();
    for (Status status : allConnectorStatus) {
      DbzConnectors dbzConnectors = new DbzConnectors();
      dbzConnectors.setName(status.getConnector().getName());
      dbzConnectors.setState(status.getConnector().getState());
      dbzConnectors.setType(status.getConnector().getType());
      dbzConnectorsService.insertOrUpdateDbzConnectors(dbzConnectors);
    }
  }

  @PreAuthorize("@ss.hasPermi('dbz:connectors:list')")
  @GetMapping("/listByClusterId/{id}")
  public TableDataInfo list(@PathVariable Long id)
  {
    getAllConnectors();
    startPage();
    DbzConnectors dbzConnectors = new DbzConnectors();
    dbzConnectors.setClusterId(id);
    List<DbzConnectors> list = dbzConnectorsService.selectDbzConnectorsList(dbzConnectors);
    return getDataTable(list);
  }
}
