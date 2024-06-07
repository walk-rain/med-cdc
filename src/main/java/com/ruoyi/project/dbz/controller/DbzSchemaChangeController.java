package com.ruoyi.project.dbz.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.framework.aspectj.lang.annotation.Log;
import com.ruoyi.framework.aspectj.lang.enums.BusinessType;
import com.ruoyi.project.dbz.domain.DbzSchemaChange;
import com.ruoyi.project.dbz.service.IDbzSchemaChangeService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 结构跟踪Controller
 *
 * @author ruoyi
 * @date 2024-05-31
 */
@RestController
@RequestMapping("/dbz/change")
public class DbzSchemaChangeController extends BaseController
{
  @Autowired
  private IDbzSchemaChangeService dbzSchemaChangeService;

  /**
   * 查询结构跟踪列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:change:list')")
  @GetMapping("/list")
  public TableDataInfo list(DbzSchemaChange dbzSchemaChange)
  {
    startPage();
    List<DbzSchemaChange> list = dbzSchemaChangeService.selectDbzSchemaChangeList(dbzSchemaChange);
    return getDataTable(list);
  }

  /**
   * 导出结构跟踪列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:change:export')")
  @Log(title = "结构跟踪", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, DbzSchemaChange dbzSchemaChange)
  {
    List<DbzSchemaChange> list = dbzSchemaChangeService.selectDbzSchemaChangeList(dbzSchemaChange);
    ExcelUtil<DbzSchemaChange> util = new ExcelUtil<DbzSchemaChange>(DbzSchemaChange.class);
    util.exportExcel(response, list, "结构跟踪数据");
  }

  /**
   * 获取结构跟踪详细信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:change:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(dbzSchemaChangeService.selectDbzSchemaChangeById(id));
  }

  /**
   * 新增结构跟踪
   */
  @PreAuthorize("@ss.hasPermi('dbz:change:add')")
  @Log(title = "结构跟踪", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody DbzSchemaChange dbzSchemaChange)
  {
    return toAjax(dbzSchemaChangeService.insertDbzSchemaChange(dbzSchemaChange));
  }

  /**
   * 修改结构跟踪
   */
  @PreAuthorize("@ss.hasPermi('dbz:change:edit')")
  @Log(title = "结构跟踪", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody DbzSchemaChange dbzSchemaChange)
  {
    return toAjax(dbzSchemaChangeService.updateDbzSchemaChange(dbzSchemaChange));
  }

  /**
   * 删除结构跟踪
   */
  @PreAuthorize("@ss.hasPermi('dbz:change:remove')")
  @Log(title = "结构跟踪", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(dbzSchemaChangeService.deleteDbzSchemaChangeByIds(ids));
  }

  @PreAuthorize("@ss.hasPermi('dbz:change:edit')")
  @Log(title = "结构跟踪", businessType = BusinessType.UPDATE)
  @GetMapping("/pullFromCluster")
  public void pullFromCluster(@RequestParam("clusterId") Long clusterId,
                              @RequestParam("isFromBeginning") boolean isFromBeginning)
  {
    dbzSchemaChangeService.getSchemaChangesFromClusterAndSave(clusterId, isFromBeginning);
  }

  @PreAuthorize("@ss.hasPermi('dbz:change:remove')")
  @Log(title = "结构跟踪", businessType = BusinessType.DELETE)
  @DeleteMapping("/truncate")
  public void truncate()
  {
    dbzSchemaChangeService.truncateDbzSchemaChangeCascade();
  }
}

