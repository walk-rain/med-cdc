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
import com.ruoyi.project.dbz.domain.DbzConsumerOffsetsHistory;
import com.ruoyi.project.dbz.service.IDbzConsumerOffsetsHistoryService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 消费者偏移量历史记录Controller
 *
 * @author ruoyi
 * @date 2024-05-28
 */
@RestController
@RequestMapping("/dbz/consumer_offsets_history")
public class DbzConsumerOffsetsHistoryController extends BaseController
{
  @Autowired
  private IDbzConsumerOffsetsHistoryService dbzConsumerOffsetsHistoryService;

  /**
   * 查询消费者偏移量历史记录列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:list')")
  @GetMapping("/list")
  public TableDataInfo list(DbzConsumerOffsetsHistory dbzConsumerOffsetsHistory)
  {
    startPage();
    List<DbzConsumerOffsetsHistory> list = dbzConsumerOffsetsHistoryService.selectDbzConsumerOffsetsHistoryList(dbzConsumerOffsetsHistory);
    return getDataTable(list);
  }

  /**
   * 导出消费者偏移量历史记录列表
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:export')")
  @Log(title = "消费者偏移量历史记录", businessType = BusinessType.EXPORT)
  @PostMapping("/export")
  public void export(HttpServletResponse response, DbzConsumerOffsetsHistory dbzConsumerOffsetsHistory)
  {
    List<DbzConsumerOffsetsHistory> list = dbzConsumerOffsetsHistoryService.selectDbzConsumerOffsetsHistoryList(dbzConsumerOffsetsHistory);
    ExcelUtil<DbzConsumerOffsetsHistory> util = new ExcelUtil<DbzConsumerOffsetsHistory>(DbzConsumerOffsetsHistory.class);
    util.exportExcel(response, list, "消费者偏移量历史记录数据");
  }

  /**
   * 获取消费者偏移量历史记录详细信息
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long id)
  {
    return success(dbzConsumerOffsetsHistoryService.selectDbzConsumerOffsetsHistoryById(id));
  }

  /**
   * 新增消费者偏移量历史记录
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:add')")
  @Log(title = "消费者偏移量历史记录", businessType = BusinessType.INSERT)
  @PostMapping
  public AjaxResult add(@RequestBody DbzConsumerOffsetsHistory dbzConsumerOffsetsHistory)
  {
    return toAjax(dbzConsumerOffsetsHistoryService.insertDbzConsumerOffsetsHistory(dbzConsumerOffsetsHistory));
  }

  /**
   * 修改消费者偏移量历史记录
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:edit')")
  @Log(title = "消费者偏移量历史记录", businessType = BusinessType.UPDATE)
  @PutMapping
  public AjaxResult edit(@RequestBody DbzConsumerOffsetsHistory dbzConsumerOffsetsHistory)
  {
    return toAjax(dbzConsumerOffsetsHistoryService.updateDbzConsumerOffsetsHistory(dbzConsumerOffsetsHistory));
  }

  /**
   * 删除消费者偏移量历史记录
   */
  @PreAuthorize("@ss.hasPermi('dbz:offsets:remove')")
  @Log(title = "消费者偏移量历史记录", businessType = BusinessType.DELETE)
  @DeleteMapping("/{ids}")
  public AjaxResult remove(@PathVariable Long[] ids)
  {
    return toAjax(dbzConsumerOffsetsHistoryService.deleteDbzConsumerOffsetsHistoryByIds(ids));
  }

  @PreAuthorize("@ss.hasPermi('dbz:offsets:query')")
  @GetMapping(value = "/increment/{id}")
  public AjaxResult getIncrement(@PathVariable("id") Long clusterId)
  {
    return success(dbzConsumerOffsetsHistoryService.selectDbzConsumerOffsetsIncrement(clusterId));
  }
}

