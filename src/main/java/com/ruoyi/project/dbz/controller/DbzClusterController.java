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
import com.ruoyi.project.dbz.domain.DbzCluster;
import com.ruoyi.project.dbz.service.IDbzClusterService;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.page.TableDataInfo;

/**
 * 集群配置Controller
 *
 * @author ruoyi
 * @date 2023-09-03
 */
@RestController
@RequestMapping("/dbz/cluster")
public class DbzClusterController extends BaseController
{
    @Autowired
    private IDbzClusterService dbzClusterService;

    /**
     * 查询集群配置列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:cluster:list')")
    @GetMapping("/list")
    public TableDataInfo list(DbzCluster dbzCluster)
    {
        startPage();
        List<DbzCluster> list = dbzClusterService.selectDbzClusterList(dbzCluster);
        return getDataTable(list);
    }

    /**
     * 导出集群配置列表
     */
    @PreAuthorize("@ss.hasPermi('dbz:cluster:export')")
    @Log(title = "集群配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DbzCluster dbzCluster)
    {
        List<DbzCluster> list = dbzClusterService.selectDbzClusterList(dbzCluster);
        ExcelUtil<DbzCluster> util = new ExcelUtil<DbzCluster>(DbzCluster.class);
        util.exportExcel(response, list, "集群配置数据");
    }

    /**
     * 获取集群配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('dbz:cluster:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(dbzClusterService.selectDbzClusterById(id));
    }

    /**
     * 新增集群配置
     */
    @PreAuthorize("@ss.hasPermi('dbz:cluster:add')")
    @Log(title = "集群配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DbzCluster dbzCluster)
    {
        return toAjax(dbzClusterService.insertDbzCluster(dbzCluster));
    }

    /**
     * 修改集群配置
     */
    @PreAuthorize("@ss.hasPermi('dbz:cluster:edit')")
    @Log(title = "集群配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DbzCluster dbzCluster)
    {
        return toAjax(dbzClusterService.updateDbzCluster(dbzCluster));
    }

    /**
     * 删除集群配置
     */
    @PreAuthorize("@ss.hasPermi('dbz:cluster:remove')")
    @Log(title = "集群配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(dbzClusterService.deleteDbzClusterByIds(ids));
    }

    /**
     * 测试zookeeper连接
     * @param dbzCluster
     * @return
     */
    @PreAuthorize("@ss.hasPermi('dbz:cluster:query')")
    @PostMapping("/testZK")
    public AjaxResult testZK(@RequestBody DbzCluster dbzCluster)
    {
        return success(dbzClusterService.testZookeeper(dbzCluster));
    }

    /**
     * 测试kafka连接
     * @param dbzCluster
     * @return
     */
    @PreAuthorize("@ss.hasPermi('dbz:cluster:query')")
    @PostMapping("/testKafka")
    public AjaxResult testKafka(@RequestBody DbzCluster dbzCluster)
    {
        return success(dbzClusterService.testKafka(dbzCluster));
    }

    /**
     * 测试kafka connect连接
     * @param dbzCluster
     * @return
     */
    @PreAuthorize("@ss.hasPermi('dbz:cluster:query')")
    @PostMapping("/testConnect")
    public AjaxResult testConnect(@RequestBody DbzCluster dbzCluster)
    {
        return success(dbzClusterService.testConnect(dbzCluster));
    }
}