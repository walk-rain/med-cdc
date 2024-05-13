package com.ruoyi.project.dbz.service.impl;

import java.util.List;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.dbz.api.KafkaConnectAPI;
import com.ruoyi.project.dbz.domain.DbzCluster;
import com.ruoyi.project.dbz.domain.DbzPlugin;
import com.ruoyi.project.dbz.service.IDbzClusterService;
import com.ruoyi.project.dbz.service.IDbzPluginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzPluginConfigMapper;
import com.ruoyi.project.dbz.domain.DbzPluginConfig;
import com.ruoyi.project.dbz.service.IDbzPluginConfigService;

/**
 * 同步配置Service业务层处理
 *
 * @author ruoyi
 * @date 2023-08-26
 */
@Service
public class DbzPluginConfigServiceImpl implements IDbzPluginConfigService
{
    @Autowired
    private DbzPluginConfigMapper dbzPluginConfigMapper;

    @Autowired
    private IDbzClusterService dbzClusterService;

    @Autowired
    private IDbzPluginService dbzPluginService;

    /**
     * 查询同步配置
     *
     * @param id 同步配置主键
     * @return 同步配置
     */
    @Override
    public DbzPluginConfig selectDbzPluginConfigById(Long id)
    {
        return dbzPluginConfigMapper.selectDbzPluginConfigById(id);
    }

    /**
     * 查询同步配置列表
     *
     * @param DbzPluginConfig 同步配置
     * @return 同步配置
     */
    @Override
    public List<DbzPluginConfig> selectDbzPluginConfigList(DbzPluginConfig DbzPluginConfig)
    {
        return dbzPluginConfigMapper.selectDbzPluginConfigList(DbzPluginConfig);
    }

    /**
     * 新增同步配置
     *
     * @param DbzPluginConfig 同步配置
     * @return 结果
     */
    @Override
    public int insertDbzPluginConfig(DbzPluginConfig DbzPluginConfig)
    {
        DbzPluginConfig.setCreateTime(DateUtils.getNowDate());
        return dbzPluginConfigMapper.insertDbzPluginConfig(DbzPluginConfig);
    }

    /**
     * 修改同步配置
     *
     * @param DbzPluginConfig 同步配置
     * @return 结果
     */
    @Override
    public int updateDbzPluginConfig(DbzPluginConfig DbzPluginConfig)
    {
        DbzPluginConfig.setUpdateTime(DateUtils.getNowDate());
        return dbzPluginConfigMapper.updateDbzPluginConfig(DbzPluginConfig);
    }

    /**
     * 批量删除同步配置
     *
     * @param ids 需要删除的同步配置主键
     * @return 结果
     */
    @Override
    public int deleteDbzPluginConfigByIds(Long[] ids)
    {
        return dbzPluginConfigMapper.deleteDbzPluginConfigByIds(ids);
    }

    /**
     * 删除同步配置信息
     *
     * @param id 同步配置主键
     * @return 结果
     */
    @Override
    public int deleteDbzPluginConfigById(Long id)
    {
        return dbzPluginConfigMapper.deleteDbzPluginConfigById(id);
    }

    @Override
    public List<DbzPluginConfig> selectDbzPluginConfigByPid(Long pid) {
        return dbzPluginConfigMapper.selectDbzPluginConfigByPid(pid);
    }

    @Override
    public int getPluginConfigsFromClusterAndSave(Long pluginId) {
        DbzPlugin plugin = getPluginById(pluginId);
        if (plugin == null) {
            return 0;
        }
        DbzCluster cluster = getClusterById(plugin.getClusterId());
        if (cluster == null) {
            return 0;
        }
        KafkaConnectAPI api = new KafkaConnectAPI(cluster.getConnectServers());
        String result = api.getConnectorPluginConfigs(plugin.getClassName());
        int cnt = 0;
        try {
            JSONArray array = JSONArray.parseArray(result);
            for (Object obj : array) {
                JSONObject item = (JSONObject) obj;
                DbzPluginConfig config = new DbzPluginConfig();
                config.setPid(pluginId);
                config.setName(item.getString("name"));
                config.setType(item.getString("type"));
                config.setRequired(item.getBoolean("required"));
                config.setDefaultValue(item.getString("default_value"));
                config.setImportance(item.getString("importance"));
                config.setDocumentation(item.getString("documentation"));
                config.setGroupName(item.getString("group"));
                config.setWidth(item.getString("width"));
                config.setDisplayName(item.getString(item.getString("display_name")));
                config.setDependents(item.getString("dependents"));
                config.setOrderNum(item.getInteger("order"));
                if (!config.getName().isEmpty()) {
                    List<DbzPluginConfig> dbzPluginConfigs = dbzPluginConfigMapper.selectDbzPluginConfigByUniqueCols(config);
                    if (dbzPluginConfigs!=null && !dbzPluginConfigs.isEmpty()) {
                        config.setId(dbzPluginConfigs.get(0).getId());
                        config.setUpdateTime(DateUtils.getNowDate());
                        dbzPluginConfigMapper.updateDbzPluginConfig(config);
                    } else {
                        config.setCreateTime(DateUtils.getNowDate());
                        dbzPluginConfigMapper.insertDbzPluginConfig(config);
                    }
                    cnt ++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cnt;
    }

    private DbzCluster getClusterById(Long clusterId) {
        return dbzClusterService.selectDbzClusterById(clusterId);
    }

    private DbzPlugin getPluginById(Long pluginId) {
        return dbzPluginService.selectDbzPluginById(pluginId);
    }
}