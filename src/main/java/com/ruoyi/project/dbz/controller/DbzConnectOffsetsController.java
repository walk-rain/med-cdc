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
import com.ruoyi.project.dbz.domain.DbzConnectOffsets;
import com.ruoyi.project.dbz.service.IDbzConnectOffsetsService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * connect偏移量信息缓存Controller
 *
 * @author ruoyi
 * @date 2024-04-15
 */
@RestController
@RequestMapping("/dbz/connect-offsets")
public class DbzConnectOffsetsController extends BaseController
{
  @Autowired
  private IDbzConnectOffsetsService dbzConnectOffsetsService;

  /**
   * 查询connect偏移量信息缓存列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:list')")
  @GetMapping("/list")
  public TableDataInfo list(DbzConnectOffsets dbzConnectOffsets)
  {
    startPage();
    List<DbzConnectOffsets> list = dbzConnectOffsetsService.selectDbzConnectOffsetsList(dbzConnectOffsets);
    return getDataTable(list);
  }

  /**
   * 导出connect偏移量信息缓存列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:export')")
  @Log(title = "connect偏移量信息缓存", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, DbzConnectOffsets dbzConnectOffsets)
  {
    List<DbzConnectOffsets> list = dbzConnectOffsetsService.selectDbzConnectOffsetsList(dbzConnectOffsets);
    ExcelUtil<DbzConnectOffsets> util = new ExcelUtil<DbzConnectOffsets>(DbzConnectOffsets.class);
    util.exportExcel(response, list, "connect偏移量信息缓存数据");
  }

  /**
   * 获取connect偏移量信息缓存详细信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(dbzConnectOffsetsService.selectDbzConnectOffsetsById(id));
  }

  /**
   * 新增connect偏移量信息缓存
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:add')")
  @Log(title = "connect偏移量信息缓存", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody DbzConnectOffsets dbzConnectOffsets)
  {
    return toAjax(dbzConnectOffsetsService.insertDbzConnectOffsets(dbzConnectOffsets));
  }

  /**
   * 修改connect偏移量信息缓存
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:edit')")
  @Log(title = "connect偏移量信息缓存", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody DbzConnectOffsets dbzConnectOffsets)
  {
    return toAjax(dbzConnectOffsetsService.updateDbzConnectOffsets(dbzConnectOffsets));
  }

  /**
   * 删除connect偏移量信息缓存
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:remove')")
  @Log(title = "connect偏移量信息缓存", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(dbzConnectOffsetsService.deleteDbzConnectOffsetsByIds(ids));
  }

  @PreAuthorize("@ss.hasPermi('dbz:offsets:edit')")
  @Log(title = "获取全部的偏移量", businessType = BusinessType.DELETE)
  @GetMapping("/listAll/{clusterId}")
  public void getAllConnectOffsets(@PathVariable Long clusterId) {
    dbzConnectOffsetsService.getAllConnectOffsets(clusterId);
  }

  @PreAuthorize("@ss.hasPermi('dbz:offsets:remove')")
  @Log(title = "connect偏移量信息缓存", businessType = BusinessType.DELETE)
  @DeleteMapping("/truncate")
  public void truncate()
  {
    dbzConnectOffsetsService.truncateDbzConnectOffsets();
  }
}

