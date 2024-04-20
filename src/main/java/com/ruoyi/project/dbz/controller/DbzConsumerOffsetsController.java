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
import com.ruoyi.project.dbz.domain.DbzConsumerOffsets;
import com.ruoyi.project.dbz.service.IDbzConsumerOffsetsService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 消费者偏移量信息缓存Controller
 *
 * @author ruoyi
 * @date 2024-04-16
 */
@RestController
@RequestMapping("/dbz/consumer-offsets")
public class DbzConsumerOffsetsController extends BaseController
{
  @Autowired
  private IDbzConsumerOffsetsService dbzConsumerOffsetsService;

  /**
   * 查询消费者偏移量信息缓存列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:list')")
  @GetMapping("/list")
  public TableDataInfo list(DbzConsumerOffsets dbzConsumerOffsets)
  {
    startPage();
    List<DbzConsumerOffsets> list = dbzConsumerOffsetsService.selectDbzConsumerOffsetsList(dbzConsumerOffsets);
    return getDataTable(list);
  }

  /**
   * 导出消费者偏移量信息缓存列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:export')")
  @Log(title = "消费者偏移量信息缓存", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, DbzConsumerOffsets dbzConsumerOffsets)
  {
    List<DbzConsumerOffsets> list = dbzConsumerOffsetsService.selectDbzConsumerOffsetsList(dbzConsumerOffsets);
    ExcelUtil<DbzConsumerOffsets> util = new ExcelUtil<DbzConsumerOffsets>(DbzConsumerOffsets.class);
    util.exportExcel(response, list, "消费者偏移量信息缓存数据");
  }

  /**
   * 获取消费者偏移量信息缓存详细信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(dbzConsumerOffsetsService.selectDbzConsumerOffsetsById(id));
  }

  /**
   * 新增消费者偏移量信息缓存
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:add')")
  @Log(title = "消费者偏移量信息缓存", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody DbzConsumerOffsets dbzConsumerOffsets)
  {
    return toAjax(dbzConsumerOffsetsService.insertDbzConsumerOffsets(dbzConsumerOffsets));
  }

  /**
   * 修改消费者偏移量信息缓存
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:edit')")
  @Log(title = "消费者偏移量信息缓存", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody DbzConsumerOffsets dbzConsumerOffsets)
  {
    return toAjax(dbzConsumerOffsetsService.updateDbzConsumerOffsets(dbzConsumerOffsets));
  }

  /**
   * 删除消费者偏移量信息缓存
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:remove')")
  @Log(title = "消费者偏移量信息缓存", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(dbzConsumerOffsetsService.deleteDbzConsumerOffsetsByIds(ids));
  }

  @PreAuthorize("@ss.hasPermi('dbz:offsets:edit')")
  @Log(title = "获取全部的偏移量", businessType = BusinessType.UPDATE)
  @GetMapping("/listAll/{clusterId}")
  public void getAllConsumerOffsets(@PathVariable Long clusterId) {
    dbzConsumerOffsetsService.getAllConsumerOffsets(clusterId);
  }

  @PreAuthorize("@ss.hasPermi('dbz:offsets:remove')")
  @Log(title = "消费者偏移量信息缓存", businessType = BusinessType.DELETE)
  @DeleteMapping("/truncate")
  public void truncate()
  {
    dbzConsumerOffsetsService.truncateDbzConsumerOffsets();
  }
}
