package com.ruoyi.project.dbz.controller;

import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.project.dbz.domain.DbzCreateRequest;
import com.ruoyi.project.dbz.domain.DbzCreateResponse;
import com.ruoyi.project.dbz.service.IDbzCreateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dbz/create")
public class DbzCreateController extends BaseController {

    @Autowired
    IDbzCreateService iDbzCreateService;

    @PreAuthorize("@ss.hasPermi('dbz:config:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult listAllTables(@PathVariable("id") Long dbId)
    {
        return success(iDbzCreateService.listAllTables(dbId));
    }

    @PreAuthorize("@ss.hasPermi('dbz:config:query')")
    @PostMapping(value = "/listProperties")
    public AjaxResult listProperties(@RequestBody DbzCreateRequest request) {
        return success(iDbzCreateService.listProperties(request));
    }
}
