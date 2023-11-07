package com.ruoyi.project.dbz.service;

import java.util.List;
import com.ruoyi.project.dbz.domain.DbzCluster;
import com.ruoyi.project.dbz.domain.DbzResponse;

/**
 * 集群配置Service接口
 *
 * @author ruoyi
 * @date 2023-09-03
 */
public interface IDbzClusterService
{
    /**
     * 查询集群配置
     *
     * @param id 集群配置主键
     * @return 集群配置
     */
    public DbzCluster selectDbzClusterById(Long id);

    /**
     * 查询集群配置列表
     *
     * @param dbzCluster 集群配置
     * @return 集群配置集合
     */
    public List<DbzCluster> selectDbzClusterList(DbzCluster dbzCluster);

    /**
     * 新增集群配置
     *
     * @param dbzCluster 集群配置
     * @return 结果
     */
    public int insertDbzCluster(DbzCluster dbzCluster);

    /**
     * 修改集群配置
     *
     * @param dbzCluster 集群配置
     * @return 结果
     */
    public int updateDbzCluster(DbzCluster dbzCluster);

    /**
     * 批量删除集群配置
     *
     * @param ids 需要删除的集群配置主键集合
     * @return 结果
     */
    public int deleteDbzClusterByIds(Long[] ids);

    /**
     * 删除集群配置信息
     *
     * @param id 集群配置主键
     * @return 结果
     */
    public int deleteDbzClusterById(Long id);

    public DbzResponse testZookeeper(DbzCluster dbzCluster);

    public DbzResponse testKafka(DbzCluster dbzCluster);

    public DbzResponse testConnect(DbzCluster dbzCluster);
}