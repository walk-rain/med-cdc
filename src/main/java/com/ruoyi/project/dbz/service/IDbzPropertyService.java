package com.ruoyi.project.dbz.service;

import java.util.List;
import com.ruoyi.project.dbz.domain.DbzProperty;

/**
 * 同步配置Service接口
 *
 * @author ruoyi
 * @date 2023-08-26
 */
public interface IDbzPropertyService
{
    /**
     * 查询同步配置
     *
     * @param id 同步配置主键
     * @return 同步配置
     */
    public DbzProperty selectDbzPropertyById(Long id);

    /**
     * 查询同步配置列表
     *
     * @param dbzProperty 同步配置
     * @return 同步配置集合
     */
    public List<DbzProperty> selectDbzPropertyList(DbzProperty dbzProperty);

    /**
     * 新增同步配置
     *
     * @param dbzProperty 同步配置
     * @return 结果
     */
    public int insertDbzProperty(DbzProperty dbzProperty);

    /**
     * 修改同步配置
     *
     * @param dbzProperty 同步配置
     * @return 结果
     */
    public int updateDbzProperty(DbzProperty dbzProperty);

    /**
     * 批量删除同步配置
     *
     * @param ids 需要删除的同步配置主键集合
     * @return 结果
     */
    public int deleteDbzPropertyByIds(Long[] ids);

    /**
     * 删除同步配置信息
     *
     * @param id 同步配置主键
     * @return 结果
     */
    public int deleteDbzPropertyById(Long id);

    public List<DbzProperty> getByPid(Long pid);
}