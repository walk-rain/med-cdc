package com.ruoyi.project.dbz.service.impl;

import java.util.List;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.dbz.api.KafkaConnectAPI;
import com.ruoyi.project.dbz.domain.DbzCluster;
import com.ruoyi.project.dbz.service.IDbzClusterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzPluginMapper;
import com.ruoyi.project.dbz.domain.DbzPlugin;
import com.ruoyi.project.dbz.service.IDbzPluginService;

/**
 * 同步插件Service业务层处理
 *
 * @author ruoyi
 * @date 2023-09-02
 */
@Service
public class DbzPluginServiceImpl implements IDbzPluginService
{
    @Autowired
    private DbzPluginMapper dbzPluginMapper;

    @Autowired
    private IDbzClusterService dbzClusterService;

    /**
     * 查询同步插件
     *
     * @param id 同步插件主键
     * @return 同步插件
     */
    @Override
    public DbzPlugin selectDbzPluginById(Long id)
    {
        return dbzPluginMapper.selectDbzPluginById(id);
    }

    /**
     * 查询同步插件列表
     *
     * @param dbzPlugin 同步插件
     * @return 同步插件
     */
    @Override
    public List<DbzPlugin> selectDbzPluginList(DbzPlugin dbzPlugin)
    {
        return dbzPluginMapper.selectDbzPluginList(dbzPlugin);
    }

    /**
     * 新增同步插件
     *
     * @param dbzPlugin 同步插件
     * @return 结果
     */
    @Override
    public int insertDbzPlugin(DbzPlugin dbzPlugin)
    {
        dbzPlugin.setCreateTime(DateUtils.getNowDate());
        return dbzPluginMapper.insertDbzPlugin(dbzPlugin);
    }

    /**
     * 修改同步插件
     *
     * @param dbzPlugin 同步插件
     * @return 结果
     */
    @Override
    public int updateDbzPlugin(DbzPlugin dbzPlugin)
    {
        dbzPlugin.setUpdateTime(DateUtils.getNowDate());
        return dbzPluginMapper.updateDbzPlugin(dbzPlugin);
    }

    /**
     * 批量删除同步插件
     *
     * @param ids 需要删除的同步插件主键
     * @return 结果
     */
    @Override
    public int deleteDbzPluginByIds(Long[] ids)
    {
        return dbzPluginMapper.deleteDbzPluginByIds(ids);
    }

    /**
     * 删除同步插件信息
     *
     * @param id 同步插件主键
     * @return 结果
     */
    @Override
    public int deleteDbzPluginById(Long id)
    {
        return dbzPluginMapper.deleteDbzPluginById(id);
    }

    @Override
    public int getPluginsFromClusterAndSave(Long clusterId) {
        DbzCluster cluster = getClusterById(clusterId);
        if (cluster == null) {
            return 0;
        }
        KafkaConnectAPI api = new KafkaConnectAPI(cluster.getConnectServers());
        String result = api.getConnectorPlugins();
        int cnt = 0;
        try {
            JSONArray array = JSONArray.parseArray(result);
            for (Object obj : array) {
                JSONObject item = (JSONObject) obj;
                DbzPlugin plugin = new DbzPlugin();
                plugin.setClusterId(clusterId);
                plugin.setVersion(item.getString("version"));
                plugin.setType(item.getString("type"));
                plugin.setClassName(item.getString("class"));
                if (!plugin.getClassName().isEmpty() && !plugin.getType().isEmpty()) {
                    List<DbzPlugin> dbzPlugins = dbzPluginMapper.selectDbzPluginByUniqueCols(plugin);
                    if (dbzPlugins!=null && !dbzPlugins.isEmpty()) {
                        plugin.setId(dbzPlugins.get(0).getId());
                        plugin.setUpdateTime(DateUtils.getNowDate());
                        dbzPluginMapper.updateDbzPlugin(plugin);
                    } else {
                        plugin.setCreateTime(DateUtils.getNowDate());
                        dbzPluginMapper.insertDbzPlugin(plugin);
                    }
                    cnt ++;
                }
            }
        } catch (Exception ignored) {}

        return cnt;
    }

    @Override
    public DbzPlugin selectDbzPluginByUniqueCols(DbzPlugin dbzPlugin) {
        List<DbzPlugin> plugins = dbzPluginMapper.selectDbzPluginByUniqueCols(dbzPlugin);
        if (plugins == null || plugins.isEmpty()) {
            return null;
        } else {
            return plugins.get(0);
        }
    }

    private DbzCluster getClusterById(Long clusterId) {
        return dbzClusterService.selectDbzClusterById(clusterId);
    }
}