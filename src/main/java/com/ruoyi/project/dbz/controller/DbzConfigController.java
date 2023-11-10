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
  @GetMapping(value = "/restart")
  public AjaxResult restartTask(@RequestParam("id") Long connectorId, @RequestParam("taskId") int taskId)
  {
    System.out.println("restart: " + connectorId + " " + taskId);
    return success(dbzConfigService.restartTask(connectorId, taskId));
  }
}
