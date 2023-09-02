package com.ruoyi.project.dbz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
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
}