package com.ruoyi.project.dbz.controller;

import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.project.dbz.service.IDatabaseInfoService;
import com.ruoyi.project.dbz.v1.Version;
import com.ruoyi.project.dbz.v1.oracle.LogConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;

import static com.ruoyi.framework.web.domain.AjaxResult.error;
import static com.ruoyi.framework.web.domain.AjaxResult.success;

@RestController
@RequestMapping("/dbz/database/info")
public class DatabaseInfoController {
    @Autowired
    private IDatabaseInfoService databaseInfoService;

    @PreAuthorize("@ss.hasPermi('dbz:database:query')")
    @GetMapping(value = "/version/{id}")
    public AjaxResult getVersion(@PathVariable("id") Long id)
    {
        try {
            Version version = databaseInfoService.getVersion(id);
            return success(version);
        } catch (SQLException e) {
            return error(e.getMessage());
        }
    }

    @PreAuthorize("@ss.hasPermi('dbz:database:query')")
    @GetMapping(value = "/config/{id}")
    public AjaxResult getConfig(@PathVariable("id") Long id)
    {
        try {
            LogConfig oracleLogConfig = databaseInfoService.getOracleLogConfig(id);
            return success(oracleLogConfig);
        } catch (SQLException e) {
            return error(e.getMessage());
        }
    }
}
