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
import com.ruoyi.project.dbz.domain.DbzSchemaChangeColumn;
import com.ruoyi.project.dbz.service.IDbzSchemaChangeColumnService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 结构跟踪字段信息Controller
 *
 * @author ruoyi
 * @date 2024-06-06
 */
@RestController
@RequestMapping("/dbz/change_column")
public class DbzSchemaChangeColumnController extends BaseController
{
  @Autowired
  private IDbzSchemaChangeColumnService dbzSchemaChangeColumnService;

  /**
   * 查询结构跟踪字段信息列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:changeColumn:list')")
  @GetMapping("/list")
  public TableDataInfo list(DbzSchemaChangeColumn dbzSchemaChangeColumn)
  {
    startPage();
    List<DbzSchemaChangeColumn> list = dbzSchemaChangeColumnService.selectDbzSchemaChangeColumnList(dbzSchemaChangeColumn);
    return getDataTable(list);
  }

  /**
   * 导出结构跟踪字段信息列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:changeColumn:export')")
  @Log(title = "结构跟踪字段信息", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, DbzSchemaChangeColumn dbzSchemaChangeColumn)
  {
    List<DbzSchemaChangeColumn> list = dbzSchemaChangeColumnService.selectDbzSchemaChangeColumnList(dbzSchemaChangeColumn);
    ExcelUtil<DbzSchemaChangeColumn> util = new ExcelUtil<DbzSchemaChangeColumn>(DbzSchemaChangeColumn.class);
    util.exportExcel(response, list, "结构跟踪字段信息数据");
  }

  /**
   * 获取结构跟踪字段信息详细信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:changeColumn:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(dbzSchemaChangeColumnService.selectDbzSchemaChangeColumnById(id));
  }

  /**
   * 新增结构跟踪字段信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:changeColumn:add')")
  @Log(title = "结构跟踪字段信息", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody DbzSchemaChangeColumn dbzSchemaChangeColumn)
  {
    return toAjax(dbzSchemaChangeColumnService.insertDbzSchemaChangeColumn(dbzSchemaChangeColumn));
  }

  /**
   * 修改结构跟踪字段信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:changeColumn:edit')")
  @Log(title = "结构跟踪字段信息", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody DbzSchemaChangeColumn dbzSchemaChangeColumn)
  {
    return toAjax(dbzSchemaChangeColumnService.updateDbzSchemaChangeColumn(dbzSchemaChangeColumn));
  }

  /**
   * 删除结构跟踪字段信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:changeColumn:remove')")
  @Log(title = "结构跟踪字段信息", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(dbzSchemaChangeColumnService.deleteDbzSchemaChangeColumnByIds(ids));
  }
}
