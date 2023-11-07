package com.ruoyi.project.dbz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.dbz.domain.DbzResponse;
import org.I0Itec.zkclient.ZkClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzClusterMapper;
import com.ruoyi.project.dbz.domain.DbzCluster;
import com.ruoyi.project.dbz.service.IDbzClusterService;

/**
 * 集群配置Service业务层处理
 *
 * @author ruoyi
 * @date 2023-09-03
 */
@Service
public class DbzClusterServiceImpl implements IDbzClusterService
{
    @Autowired
    private DbzClusterMapper dbzClusterMapper;

    /**
     * 查询集群配置
     *
     * @param id 集群配置主键
     * @return 集群配置
     */
    @Override
    public DbzCluster selectDbzClusterById(Long id)
    {
        return dbzClusterMapper.selectDbzClusterById(id);
    }

    /**
     * 查询集群配置列表
     *
     * @param dbzCluster 集群配置
     * @return 集群配置
     */
    @Override
    public List<DbzCluster> selectDbzClusterList(DbzCluster dbzCluster)
    {
        return dbzClusterMapper.selectDbzClusterList(dbzCluster);
    }

    /**
     * 新增集群配置
     *
     * @param dbzCluster 集群配置
     * @return 结果
     */
    @Override
    public int insertDbzCluster(DbzCluster dbzCluster)
    {
        dbzCluster.setCreateTime(DateUtils.getNowDate());
        return dbzClusterMapper.insertDbzCluster(dbzCluster);
    }

    /**
     * 修改集群配置
     *
     * @param dbzCluster 集群配置
     * @return 结果
     */
    @Override
    public int updateDbzCluster(DbzCluster dbzCluster)
    {
        dbzCluster.setUpdateTime(DateUtils.getNowDate());
        return dbzClusterMapper.updateDbzCluster(dbzCluster);
    }

    /**
     * 批量删除集群配置
     *
     * @param ids 需要删除的集群配置主键
     * @return 结果
     */
    @Override
    public int deleteDbzClusterByIds(Long[] ids)
    {
        return dbzClusterMapper.deleteDbzClusterByIds(ids);
    }

    /**
     * 删除集群配置信息
     *
     * @param id 集群配置主键
     * @return 结果
     */
    @Override
    public int deleteDbzClusterById(Long id)
    {
        return dbzClusterMapper.deleteDbzClusterById(id);
    }

    @Override
    public DbzResponse testZookeeper(DbzCluster dbzCluster) {
        DbzResponse response = new DbzResponse();
        try {
            String url = dbzCluster.getZkHost() + ":" + dbzCluster.getZkPort();
            System.out.println("zookeeper url: " + url);
            ZkClient zkClient = new ZkClient(url, 10000);
            System.out.println("连接成功");
            zkClient.close();
            response.setGood(true);
            response.setMsg("连接成功");
        } catch (Exception e) {
            response.setGood(false);
            response.setMsg(e.getMessage());
        }
        return response;
    }
}