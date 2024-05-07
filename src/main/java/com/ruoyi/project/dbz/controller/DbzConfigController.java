package com.ruoyi.project.dbz.controller;

import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.project.dbz.service.IDbzConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dbz/config")
public class DbzConfigController extends BaseController {

  @Autowired
  IDbzConfigService dbzConfigService;

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/{id}")
  public AjaxResult getInfo(@PathVariable("id") Long connectorId)
  {
    return success(dbzConfigService.getInfo(connectorId));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/status/{id}")
  public AjaxResult getStatus(@PathVariable("id") Long connectorId)
  {
    return success(dbzConfigService.getStatus(connectorId));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/restartWorker")
  public AjaxResult restartTask(@RequestParam("id") Long connectorId, @RequestParam("taskId") int taskId)
  {
    System.out.println("restart: " + connectorId + " " + taskId);
    return success(dbzConfigService.restartWorker(connectorId, taskId));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/start/{id}")
  public AjaxResult start(@PathVariable("id") Long connectorId)
  {
    return success(dbzConfigService.start(connectorId));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/stop/{id}")
  public AjaxResult stop(@PathVariable("id") Long connectorId)
  {
    return success(dbzConfigService.stop(connectorId));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/restart/{id}")
  public AjaxResult restart(@PathVariable("id") Long connectorId)
  {
    return success(dbzConfigService.restart(connectorId));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/delete/{id}")
  public AjaxResult delete(@PathVariable("id") Long connectorId)
  {
    return success(dbzConfigService.delete(connectorId));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/update")
  public AjaxResult update(@RequestParam("id") Long connectorId, @RequestParam("configJson") String configJson)
  {
    return success(dbzConfigService.updateConfig(connectorId, configJson));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/create")
  public AjaxResult create(@RequestParam("id") Long clusterId, @RequestParam("configJson") String configJson)
  {
    return success(dbzConfigService.createConfig(clusterId, configJson));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/last_connect_offset")
  public AjaxResult getLastConnectOffset(@RequestParam("id") Long clusterId, @RequestParam("key") String key)
  {
    return success(dbzConfigService.getLastConnectOffset(clusterId, key));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/last_records")
  public AjaxResult getLastTopicRecords(@RequestParam("id") Long clusterId, @RequestParam("regex") String regex)
  {
    return success(dbzConfigService.getLastTopicRecords(clusterId, regex));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/consumer_offsets")
  public AjaxResult getConsumerOffsets(@RequestParam("id") Long clusterId, @RequestParam("connectorName") String connectorName, @RequestParam("topic") String topic)
  {
    return success(dbzConfigService.getConsumerOffsets(clusterId, connectorName, topic));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:edit')")
  @GetMapping(value = "/reset_consumer_offsets")
  public AjaxResult resetConsumerOffsets(@RequestParam("clusterId") Long clusterId, @RequestParam("groupId") String groupId, @RequestParam("topic") String topic)
  {
    return success(dbzConfigService.resetConsumerOffsets(clusterId, groupId, topic));
  }

}
