package com.ruoyi.project.dbz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzPropertyMapper;
import com.ruoyi.project.dbz.domain.DbzProperty;
import com.ruoyi.project.dbz.service.IDbzPropertyService;

/**
 * 同步配置Service业务层处理
 *
 * @author ruoyi
 * @date 2023-08-26
 */
@Service
public class DbzPropertyServiceImpl implements IDbzPropertyService
{
    @Autowired
    private DbzPropertyMapper dbzPropertyMapper;

    /**
     * 查询同步配置
     *
     * @param id 同步配置主键
     * @return 同步配置
     */
    @Override
    public DbzProperty selectDbzPropertyById(Long id)
    {
        return dbzPropertyMapper.selectDbzPropertyById(id);
    }

    /**
     * 查询同步配置列表
     *
     * @param dbzProperty 同步配置
     * @return 同步配置
     */
    @Override
    public List<DbzProperty> selectDbzPropertyList(DbzProperty dbzProperty)
    {
        return dbzPropertyMapper.selectDbzPropertyList(dbzProperty);
    }

    /**
     * 新增同步配置
     *
     * @param dbzProperty 同步配置
     * @return 结果
     */
    @Override
    public int insertDbzProperty(DbzProperty dbzProperty)
    {
        dbzProperty.setCreateTime(DateUtils.getNowDate());
        return dbzPropertyMapper.insertDbzProperty(dbzProperty);
    }

    /**
     * 修改同步配置
     *
     * @param dbzProperty 同步配置
     * @return 结果
     */
    @Override
    public int updateDbzProperty(DbzProperty dbzProperty)
    {
        dbzProperty.setUpdateTime(DateUtils.getNowDate());
        return dbzPropertyMapper.updateDbzProperty(dbzProperty);
    }

    /**
     * 批量删除同步配置
     *
     * @param ids 需要删除的同步配置主键
     * @return 结果
     */
    @Override
    public int deleteDbzPropertyByIds(Long[] ids)
    {
        return dbzPropertyMapper.deleteDbzPropertyByIds(ids);
    }

    /**
     * 删除同步配置信息
     *
     * @param id 同步配置主键
     * @return 结果
     */
    @Override
    public int deleteDbzPropertyById(Long id)
    {
        return dbzPropertyMapper.deleteDbzPropertyById(id);
    }

    @Override
    public List<DbzProperty> getByPid(Long pid) {
        return dbzPropertyMapper.getDbzPropertyByPid(pid);
    }
}
