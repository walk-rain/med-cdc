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
import com.ruoyi.project.dbz.domain.DbzTopicPartitions;
import com.ruoyi.project.dbz.service.IDbzTopicPartitionsService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 主题分区信息Controller
 *
 * @author ruoyi
 * @date 2024-04-16
 */
@RestController
@RequestMapping("/dbz/partitions")
public class DbzTopicPartitionsController extends BaseController
{
  @Autowired
  private IDbzTopicPartitionsService dbzTopicPartitionsService;

  /**
   * 查询主题分区信息列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:partitions:list')")
  @GetMapping("/list")
  public TableDataInfo list(DbzTopicPartitions dbzTopicPartitions)
  {
    startPage();
    List<DbzTopicPartitions> list = dbzTopicPartitionsService.selectDbzTopicPartitionsList(dbzTopicPartitions);
    return getDataTable(list);
  }

  /**
   * 导出主题分区信息列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:partitions:export')")
  @Log(title = "主题分区信息", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, DbzTopicPartitions dbzTopicPartitions)
  {
    List<DbzTopicPartitions> list = dbzTopicPartitionsService.selectDbzTopicPartitionsList(dbzTopicPartitions);
    ExcelUtil<DbzTopicPartitions> util = new ExcelUtil<DbzTopicPartitions>(DbzTopicPartitions.class);
    util.exportExcel(response, list, "主题分区信息数据");
  }

  /**
   * 获取主题分区信息详细信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:partitions:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(dbzTopicPartitionsService.selectDbzTopicPartitionsById(id));
  }

  /**
   * 新增主题分区信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:partitions:add')")
  @Log(title = "主题分区信息", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody DbzTopicPartitions dbzTopicPartitions)
  {
    return toAjax(dbzTopicPartitionsService.insertDbzTopicPartitions(dbzTopicPartitions));
  }

  /**
   * 修改主题分区信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:partitions:edit')")
  @Log(title = "主题分区信息", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody DbzTopicPartitions dbzTopicPartitions)
  {
    return toAjax(dbzTopicPartitionsService.updateDbzTopicPartitions(dbzTopicPartitions));
  }

  /**
   * 删除主题分区信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:partitions:remove')")
  @Log(title = "主题分区信息", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(dbzTopicPartitionsService.deleteDbzTopicPartitionsByIds(ids));
  }

  @PreAuthorize("@ss.hasPermi('dbz:partitions:edit')")
  @Log(title = "获取全部的分区", businessType = BusinessType.UPDATE)
  @GetMapping("/listAll/{clusterId}")
  public void getAllTopicPartitions(@PathVariable Long clusterId) {
    dbzTopicPartitionsService.getAllTopicPartitions(clusterId);
  }

  @PreAuthorize("@ss.hasPermi('dbz:partitions:remove')")
  @Log(title = "主题分区信息", businessType = BusinessType.DELETE)
  @DeleteMapping("/truncate")
  public void truncate()
  {
    dbzTopicPartitionsService.truncateDbzTopicPartitions();
  }

}