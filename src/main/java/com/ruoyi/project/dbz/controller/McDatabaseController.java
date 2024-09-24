package com.ruoyi.project.dbz.controller;

import java.sql.SQLException;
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
import com.ruoyi.project.dbz.domain.McDatabase;
import com.ruoyi.project.dbz.service.IMcDatabaseService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 数据库连接信息Controller
 *
 * @author ruoyi
 * @date 2023-10-30
 */
@RestController
@RequestMapping("/dbz/database")
public class McDatabaseController extends BaseController
{
    @Autowired
    private IMcDatabaseService mcDatabaseService;

    /**
     * 查询数据库连接信息列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:database:list')")
    @GetMapping("/list")
    public TableDataInfo list(McDatabase mcDatabase)
    {
        startPage();
        List<McDatabase> list = mcDatabaseService.selectMcDatabaseList(mcDatabase);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('dbz:database:list')")
    @GetMapping("/listAll")
    public AjaxResult listAll(McDatabase mcDatabase)
    {
        return success(mcDatabaseService.selectMcDatabaseList(mcDatabase));
    }

    /**
     * 导出数据库连接信息列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:database:export')")
    @Log(title = "数据库连接信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, McDatabase mcDatabase)
    {
        List<McDatabase> list = mcDatabaseService.selectMcDatabaseList(mcDatabase);
        ExcelUtil<McDatabase> util = new ExcelUtil<McDatabase>(McDatabase.class);
        util.exportExcel(response, list, "数据库连接信息数据");
    }

    /**
     * 获取数据库连接信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('dbz:database:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(mcDatabaseService.selectMcDatabaseById(id));
    }

    /**
     * 新增数据库连接信息
     */
    @PreAuthorize("@ss.hasPermi('dbz:database:add')")
    @Log(title = "数据库连接信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody McDatabase mcDatabase)
    {
        return toAjax(mcDatabaseService.insertMcDatabase(mcDatabase));
    }

    /**
     * 修改数据库连接信息
     */
    @PreAuthorize("@ss.hasPermi('dbz:database:edit')")
    @Log(title = "数据库连接信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody McDatabase mcDatabase)
    {
        return toAjax(mcDatabaseService.updateMcDatabase(mcDatabase));
    }

    /**
     * 删除数据库连接信息
     */
    @PreAuthorize("@ss.hasPermi('dbz:database:remove')")
    @Log(title = "数据库连接信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mcDatabaseService.deleteMcDatabaseByIds(ids));
    }

    /**
     * 测试数据库连接
     */
    @PreAuthorize("@ss.hasPermi('dbz:database:query')")
    @PostMapping("/test")
    public AjaxResult test(@RequestBody McDatabase mcDatabase)
    {
        try {
            mcDatabaseService.test(mcDatabase);
        } catch (SQLException | ClassNotFoundException e) {
            return success(e.getMessage());
        }
        return success("连接成功");
    }

    /**
     * 查询数据库配置
     */
    @PreAuthorize("@ss.hasPermi('dbz:database:query')")
    @PostMapping("/check")
    public TableDataInfo check(@RequestBody McDatabase mcDatabase)
    {
        return getDataTable(mcDatabaseService.checkDbProperties(mcDatabase));
    }
}
