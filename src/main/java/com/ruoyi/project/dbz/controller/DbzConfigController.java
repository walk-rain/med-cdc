package com.ruoyi.project.dbz.controller;

import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.project.dbz.service.IDbzConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dbz/config")
public class DbzConfigController extends BaseController {

  @Autowired
  IDbzConfigService dbzConfigService;

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/{name}")
  public AjaxResult getInfo(@PathVariable("name") String name)
  {
    return success(dbzConfigService.getInfo(name));
  }

  @PreAuthorize("@ss.hasPermi('dbz:config:query')")
  @GetMapping(value = "/status/{name}")
  public AjaxResult getStatus(@PathVariable("name") String name)
  {
    return success(dbzConfigService.getStatus(name));
  }
}
