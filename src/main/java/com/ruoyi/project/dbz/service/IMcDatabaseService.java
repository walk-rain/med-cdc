package com.ruoyi.project.dbz.service;

import java.sql.SQLException;
import java.util.List;

import com.ruoyi.project.dbz.domain.DbProperty;
import com.ruoyi.project.dbz.domain.McDatabase;

/**
 * 数据库连接信息Service接口
 *
 * @author ruoyi
 * @date 2023-10-30
 */
public interface IMcDatabaseService
{
    /**
     * 查询数据库连接信息
     *
     * @param id 数据库连接信息主键
     * @return 数据库连接信息
     */
    public McDatabase selectMcDatabaseById(Long id);

    /**
     * 查询数据库连接信息列表
     *
     * @param mcDatabase 数据库连接信息
     * @return 数据库连接信息集合
     */
    public List<McDatabase> selectMcDatabaseList(McDatabase mcDatabase);

    /**
     * 新增数据库连接信息
     *
     * @param mcDatabase 数据库连接信息
     * @return 结果
     */
    public int insertMcDatabase(McDatabase mcDatabase);

    /**
     * 修改数据库连接信息
     *
     * @param mcDatabase 数据库连接信息
     * @return 结果
     */
    public int updateMcDatabase(McDatabase mcDatabase);

    /**
     * 批量删除数据库连接信息
     *
     * @param ids 需要删除的数据库连接信息主键集合
     * @return 结果
     */
    public int deleteMcDatabaseByIds(Long[] ids);

    /**
     * 删除数据库连接信息信息
     *
     * @param id 数据库连接信息主键
     * @return 结果
     */
    public int deleteMcDatabaseById(Long id);

    public void test(McDatabase mcDatabase) throws ClassNotFoundException, SQLException;

    public List<DbProperty> checkDbProperties(McDatabase mcDatabase);
}
