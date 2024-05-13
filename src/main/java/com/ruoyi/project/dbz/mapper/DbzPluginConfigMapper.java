package com.ruoyi.project.dbz.mapper;

import java.util.List;
import com.ruoyi.project.dbz.domain.DbzPluginConfig;

/**
 * 同步配置Mapper接口
 *
 * @author ruoyi
 * @date 2023-08-26
 */
public interface DbzPluginConfigMapper
{
    /**
     * 查询同步配置
     *
     * @param id 同步配置主键
     * @return 同步配置
     */
    public DbzPluginConfig selectDbzPluginConfigById(Long id);

    /**
     * 查询同步配置列表
     *
     * @param DbzPluginConfig 同步配置
     * @return 同步配置集合
     */
    public List<DbzPluginConfig> selectDbzPluginConfigList(DbzPluginConfig DbzPluginConfig);

    /**
     * 新增同步配置
     *
     * @param DbzPluginConfig 同步配置
     * @return 结果
     */
    public int insertDbzPluginConfig(DbzPluginConfig DbzPluginConfig);

    /**
     * 修改同步配置
     *
     * @param DbzPluginConfig 同步配置
     * @return 结果
     */
    public int updateDbzPluginConfig(DbzPluginConfig DbzPluginConfig);

    /**
     * 删除同步配置
     *
     * @param id 同步配置主键
     * @return 结果
     */
    public int deleteDbzPluginConfigById(Long id);

    /**
     * 批量删除同步配置
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDbzPluginConfigByIds(Long[] ids);

    List<DbzPluginConfig> selectDbzPluginConfigByPid(Long pid);

    List<DbzPluginConfig> selectDbzPluginConfigByUniqueCols(DbzPluginConfig DbzPluginConfig);
}