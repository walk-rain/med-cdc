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
  @PreAuthorize("@ss.hasPermi('dbz:partition:list')")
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
  @PreAuthorize("@ss.hasPermi('dbz:partition:export')")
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
  @PreAuthorize("@ss.hasPermi('dbz:partition:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(dbzTopicOffsetsHistoryService.selectDbzTopicOffsetsHistoryById(id));
  }

  /**
   * 新增主题偏移量历史记录
   */
  @PreAuthorize("@ss.hasPermi('dbz:partition:add')")
  @Log(title = "主题偏移量历史记录", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody DbzTopicOffsetsHistory dbzTopicOffsetsHistory)
  {
    return toAjax(dbzTopicOffsetsHistoryService.insertDbzTopicOffsetsHistory(dbzTopicOffsetsHistory));
  }

  /**
   * 修改主题偏移量历史记录
   */
  @PreAuthorize("@ss.hasPermi('dbz:partition:edit')")
  @Log(title = "主题偏移量历史记录", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody DbzTopicOffsetsHistory dbzTopicOffsetsHistory)
  {
    return toAjax(dbzTopicOffsetsHistoryService.updateDbzTopicOffsetsHistory(dbzTopicOffsetsHistory));
  }

  /**
   * 删除主题偏移量历史记录
   */
  @PreAuthorize("@ss.hasPermi('dbz:partition:remove')")
  @Log(title = "主题偏移量历史记录", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(dbzTopicOffsetsHistoryService.deleteDbzTopicOffsetsHistoryByIds(ids));
  }

  @PreAuthorize("@ss.hasPermi('dbz:partition:query')")
  @GetMapping(value = "/increment/{id}")
  public AjaxResult getIncrement(@PathVariable("id") Long clusterId)
  {
    return success(dbzTopicOffsetsHistoryService.selectDbzTopicOffsetsIncrement(clusterId));
  }

}

