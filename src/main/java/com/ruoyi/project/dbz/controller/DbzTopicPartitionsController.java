package com.ruoyi.project.dbz.controller;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.project.dbz.api.KafkaTopicRecord;
import com.ruoyi.project.dbz.domain.DbzTopic;
import com.ruoyi.project.dbz.domain.TopicCreate;
import com.ruoyi.project.dbz.domain.TopicQuery;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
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

  @PreAuthorize("@ss.hasPermi('dbz:partitions:edit')")
  @Log(title = "获取全部的分区", businessType = BusinessType.UPDATE)
  @GetMapping("/get_topic_partitions")
  public void getTopicPartitions(@RequestParam Long clusterId,
                                 @RequestParam String topic) {
    dbzTopicPartitionsService.getTopicPartitions(clusterId, topic);
  }


  @PreAuthorize("@ss.hasPermi('dbz:partitions:remove')")
  @Log(title = "主题分区信息", businessType = BusinessType.DELETE)
  @DeleteMapping("/truncate")
  public void truncate()
  {
    dbzTopicPartitionsService.truncateDbzTopicPartitions();
  }

  @PreAuthorize("@ss.hasPermi('dbz:partitions:list')")
  @GetMapping("/list_topic")
  public TableDataInfo listTopic(DbzTopic dbzTopic)
  {
    startPage();
    List<DbzTopic> list = dbzTopicPartitionsService.selectDbzTopicList(dbzTopic);
    return getDataTable(list);
  }

  @PreAuthorize("@ss.hasPermi('dbz:partitions:list')")
  @GetMapping("/get_topic_records")
  public TableDataInfo getTopicRecords(TopicQuery query)
  {
    List<KafkaTopicRecord> list = dbzTopicPartitionsService.getTopicRecords(query);
    return getDataTable(list);
  }

  @PreAuthorize("@ss.hasPermi('dbz:partitions:list')")
  @GetMapping("/get_topics")
  public AjaxResult getTopics(@RequestParam("clusterId") Long clusterId)
  {
    List<String> list = dbzTopicPartitionsService.getTopics(clusterId);
    Collections.sort(list);
    return success(list);
  }

  @PreAuthorize("@ss.hasPermi('dbz:partitions:list')")
  @GetMapping("/get_topic_configs")
  public AjaxResult getTopicConfigs(@RequestParam("clusterId") Long clusterId,
                                    @RequestParam("topicName") String topicName)
  {
    Map<String, String> map = dbzTopicPartitionsService.getTopicConfigs(clusterId, topicName);
    return success(map);
  }

  @PreAuthorize("@ss.hasPermi('dbz:partitions:edit')")
  @PostMapping("/update_topic_configs")
  public AjaxResult updateTopicConfigs(@RequestParam("clusterId") Long clusterId,
                                    @RequestParam("topicName") String topicName,
                                    @RequestBody Map<String, String> configMap)
  {
    return success(dbzTopicPartitionsService.updateTopicConfigs(clusterId, topicName, configMap));
  }

  @PreAuthorize("@ss.hasPermi('dbz:partitions:add')")
  @PostMapping("/create_topic")
  public AjaxResult createTopic(@RequestBody TopicCreate topicCreate)
  {
    return success(dbzTopicPartitionsService.createTopic(topicCreate));
  }

  @PreAuthorize("@ss.hasPermi('dbz:partitions:remove')")
  @DeleteMapping("/delete_topic")
  public AjaxResult deleteTopic(@RequestParam("clusterId") Long clusterId,
                                @RequestParam("topicName") String topicName)
  {
    return success(dbzTopicPartitionsService.deleteTopic(clusterId, topicName));
  }

  @PreAuthorize("@ss.hasPermi('dbz:partitions:remove')")
  @DeleteMapping("/delete_cache_topic")
  public AjaxResult deleteCacheTopic(@RequestParam("clusterId") Long clusterId,
                                @RequestParam("topicName") String topicName)
  {
    DbzTopic topic = new DbzTopic();
    topic.setClusterId(clusterId);
    topic.setTopicName(topicName);
    return success(dbzTopicPartitionsService.deleteCacheTopic(topic));
  }

}