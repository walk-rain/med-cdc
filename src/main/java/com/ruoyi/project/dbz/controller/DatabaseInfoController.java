package com.ruoyi.project.dbz.controller;

import com.github.pagehelper.PageInfo;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.framework.web.page.TableDataInfo;
import com.ruoyi.project.dbz.service.IDatabaseInfoService;
import com.ruoyi.project.dbz.v1.Version;
import com.ruoyi.project.dbz.v1.oracle.DbaFile;
import com.ruoyi.project.dbz.v1.oracle.LogConfig;
import com.ruoyi.project.dbz.v1.oracle.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/dbz/database/info")
public class DatabaseInfoController extends BaseController {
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

    @PreAuthorize("@ss.hasPermi('dbz:database:query')")
    @GetMapping(value = "/users")
    public TableDataInfo getUsers(@RequestParam("dbId") Long dbId,
                                  @RequestParam("pageNum") int pageNum,
                                  @RequestParam("pageSize") int pageSize)
    {
        try {
            int count = databaseInfoService.getOracleUserCount(dbId);
            List<User> userList = databaseInfoService.getOracleUserList(dbId,pageNum,pageSize);
            TableDataInfo rspData = new TableDataInfo();
            rspData.setCode(HttpStatus.SUCCESS);
            rspData.setMsg("查询成功");
            rspData.setRows(userList);
            rspData.setTotal(count);
            return rspData;
        } catch (SQLException e) {
            return getDataTable(null);
        }
    }

    @PreAuthorize("@ss.hasPermi('dbz:database:query')")
    @GetMapping(value = "/dba_files")
    public TableDataInfo getDbaFiles(@RequestParam("dbId") Long dbId,
                                  @RequestParam("pageNum") int pageNum,
                                  @RequestParam("pageSize") int pageSize)
    {
        try {
            int count = databaseInfoService.getOracleDbaFileCount(dbId);
            List<DbaFile> dbaFiles = databaseInfoService.getOracleDbaFileList(dbId,pageNum,pageSize);
            TableDataInfo rspData = new TableDataInfo();
            rspData.setCode(HttpStatus.SUCCESS);
            rspData.setMsg("查询成功");
            rspData.setRows(dbaFiles);
            rspData.setTotal(count);
            return rspData;
        } catch (SQLException e) {
            return getDataTable(null);
        }
    }
}
