package com.ruoyi.project.dbz.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.project.dbz.common.TimeUtil;
import com.ruoyi.project.dbz.domain.OffsetsParam;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.framework.aspectj.lang.annotation.Log;
import com.ruoyi.framework.aspectj.lang.enums.BusinessType;
import com.ruoyi.project.dbz.domain.DbzTopicOffsetsHistory;
import com.ruoyi.project.dbz.service.IDbzTopicOffsetsHistoryService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 主题偏移量历史记录Controller
 *
 * @author ruoyi
 * @date 2024-05-24
 */
@RestController
@RequestMapping("/dbz/topic_offsets_history")
public class DbzTopicOffsetsHistoryController extends BaseController
{
  @Autowired
  private IDbzTopicOffsetsHistoryService dbzTopicOffsetsHistoryService;

  /**
   * 查询主题偏移量历史记录列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:partitions:list')")
  @GetMapping("/list")
  public TableDataInfo list(DbzTopicOffsetsHistory dbzTopicOffsetsHistory)
  {
    startPage();
    List<DbzTopicOffsetsHistory> list = dbzTopicOffsetsHistoryService.selectDbzTopicOffsetsHistoryList(dbzTopicOffsetsHistory);
    return getDataTable(list);
  }

  /**
   * 导出主题偏移量历史记录列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:partitions:export')")
  @Log(title = "主题偏移量历史记录", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, DbzTopicOffsetsHistory dbzTopicOffsetsHistory)
  {
    List<DbzTopicOffsetsHistory> list = dbzTopicOffsetsHistoryService.selectDbzTopicOffsetsHistoryList(dbzTopicOffsetsHistory);
    ExcelUtil<DbzTopicOffsetsHistory> util = new ExcelUtil<DbzTopicOffsetsHistory>(DbzTopicOffsetsHistory.class);
    util.exportExcel(response, list, "主题偏移量历史记录数据");
  }

  /**
   * 获取主题偏移量历史记录详细信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:partitions:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(dbzTopicOffsetsHistoryService.selectDbzTopicOffsetsHistoryById(id));
  }

  /**
   * 新增主题偏移量历史记录
   */
  @PreAuthorize("@ss.hasPermi('dbz:partitions:add')")
  @Log(title = "主题偏移量历史记录", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody DbzTopicOffsetsHistory dbzTopicOffsetsHistory)
  {
    return toAjax(dbzTopicOffsetsHistoryService.insertDbzTopicOffsetsHistory(dbzTopicOffsetsHistory));
  }

  /**
   * 修改主题偏移量历史记录
   */
  @PreAuthorize("@ss.hasPermi('dbz:partitions:edit')")
  @Log(title = "主题偏移量历史记录", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody DbzTopicOffsetsHistory dbzTopicOffsetsHistory)
  {
    return toAjax(dbzTopicOffsetsHistoryService.updateDbzTopicOffsetsHistory(dbzTopicOffsetsHistory));
  }

  /**
   * 删除主题偏移量历史记录
   */
  @PreAuthorize("@ss.hasPermi('dbz:partitions:remove')")
  @Log(title = "主题偏移量历史记录", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(dbzTopicOffsetsHistoryService.deleteDbzTopicOffsetsHistoryByIds(ids));
  }

  @PreAuthorize("@ss.hasPermi('dbz:partitions:query')")
  @GetMapping(value = "/increment")
  public AjaxResult getIncrement(@RequestParam("clusterId") Long clusterId,
                                 @RequestParam("hours") Integer hours)
  {
    OffsetsParam param = new OffsetsParam();
    param.setClusterId(clusterId);
    param.setHours(hours);
    param.setStartDate(TimeUtil.getNowDateMinusHours(hours));
    return success(dbzTopicOffsetsHistoryService.selectDbzTopicOffsetsIncrement(param));
  }

}

