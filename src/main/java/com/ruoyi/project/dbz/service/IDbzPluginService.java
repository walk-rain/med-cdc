package com.ruoyi.project.dbz.service;

import java.util.List;
import com.ruoyi.project.dbz.domain.DbzPlugin;

/**
 * 同步插件Service接口
 *
 * @author ruoyi
 * @date 2023-09-02
 */
public interface IDbzPluginService
{
    /**
     * 查询同步插件
     *
     * @param id 同步插件主键
     * @return 同步插件
     */
    public DbzPlugin selectDbzPluginById(Long id);

    /**
     * 查询同步插件列表
     *
     * @param dbzPlugin 同步插件
     * @return 同步插件集合
     */
    public List<DbzPlugin> selectDbzPluginList(DbzPlugin dbzPlugin);

    /**
     * 新增同步插件
     *
     * @param dbzPlugin 同步插件
     * @return 结果
     */
    public int insertDbzPlugin(DbzPlugin dbzPlugin);

    /**
     * 修改同步插件
     *
     * @param dbzPlugin 同步插件
     * @return 结果
     */
    public int updateDbzPlugin(DbzPlugin dbzPlugin);

    /**
     * 批量删除同步插件
     *
     * @param ids 需要删除的同步插件主键集合
     * @return 结果
     */
    public int deleteDbzPluginByIds(Long[] ids);

    /**
     * 删除同步插件信息
     *
     * @param id 同步插件主键
     * @return 结果
     */
    public int deleteDbzPluginById(Long id);

    public int getPluginsFromClusterAndSave(Long clusterId);

    public DbzPlugin selectDbzPluginByUniqueCols(DbzPlugin dbzPlugin);
}