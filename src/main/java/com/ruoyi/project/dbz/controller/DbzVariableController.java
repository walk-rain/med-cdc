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
import com.ruoyi.project.dbz.domain.DbzVariable;
import com.ruoyi.project.dbz.service.IDbzVariableService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 变量信息Controller
 *
 * @author ruoyi
 * @date 2024-04-15
 */
@RestController
@RequestMapping("/dbz/variable")
public class DbzVariableController extends BaseController
{
  @Autowired
  private IDbzVariableService dbzVariableService;

  /**
   * 查询变量信息列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:variable:list')")
  @GetMapping("/list")
  public TableDataInfo list(DbzVariable dbzVariable)
  {
    startPage();
    List<DbzVariable> list = dbzVariableService.selectDbzVariableList(dbzVariable);
    return getDataTable(list);
  }

  /**
   * 导出变量信息列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:variable:export')")
  @Log(title = "变量信息", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, DbzVariable dbzVariable)
  {
    List<DbzVariable> list = dbzVariableService.selectDbzVariableList(dbzVariable);
    ExcelUtil<DbzVariable> util = new ExcelUtil<DbzVariable>(DbzVariable.class);
    util.exportExcel(response, list, "变量信息数据");
  }

  /**
   * 获取变量信息详细信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:variable:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(dbzVariableService.selectDbzVariableById(id));
  }

  /**
   * 新增变量信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:variable:add')")
  @Log(title = "变量信息", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody DbzVariable dbzVariable)
  {
    return toAjax(dbzVariableService.insertDbzVariable(dbzVariable));
  }

  /**
   * 修改变量信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:variable:edit')")
  @Log(title = "变量信息", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody DbzVariable dbzVariable)
  {
    return toAjax(dbzVariableService.updateDbzVariable(dbzVariable));
  }

  /**
   * 删除变量信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:variable:remove')")
  @Log(title = "变量信息", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(dbzVariableService.deleteDbzVariableByIds(ids));
  }
}

