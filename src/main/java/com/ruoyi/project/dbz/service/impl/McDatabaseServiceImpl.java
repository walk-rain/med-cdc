package com.ruoyi.project.dbz.service.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.dbz.domain.DbProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.McDatabaseMapper;
import com.ruoyi.project.dbz.domain.McDatabase;
import com.ruoyi.project.dbz.service.IMcDatabaseService;

/**
 * 数据库连接信息Service业务层处理
 *
 * @author ruoyi
 * @date 2023-10-30
 */
@Service
public class McDatabaseServiceImpl implements IMcDatabaseService
{
    @Autowired
    private McDatabaseMapper mcDatabaseMapper;

    /**
     * 查询数据库连接信息
     *
     * @param id 数据库连接信息主键
     * @return 数据库连接信息
     */
    @Override
    public McDatabase selectMcDatabaseById(Long id)
    {
        return mcDatabaseMapper.selectMcDatabaseById(id);
    }

    /**
     * 查询数据库连接信息列表
     *
     * @param mcDatabase 数据库连接信息
     * @return 数据库连接信息
     */
    @Override
    public List<McDatabase> selectMcDatabaseList(McDatabase mcDatabase)
    {
        return mcDatabaseMapper.selectMcDatabaseList(mcDatabase);
    }

    /**
     * 新增数据库连接信息
     *
     * @param mcDatabase 数据库连接信息
     * @return 结果
     */
    @Override
    public int insertMcDatabase(McDatabase mcDatabase)
    {
        mcDatabase.setCreateTime(DateUtils.getNowDate());
        return mcDatabaseMapper.insertMcDatabase(mcDatabase);
    }

    /**
     * 修改数据库连接信息
     *
     * @param mcDatabase 数据库连接信息
     * @return 结果
     */
    @Override
    public int updateMcDatabase(McDatabase mcDatabase)
    {
        mcDatabase.setUpdateTime(DateUtils.getNowDate());
        return mcDatabaseMapper.updateMcDatabase(mcDatabase);
    }

    /**
     * 批量删除数据库连接信息
     *
     * @param ids 需要删除的数据库连接信息主键
     * @return 结果
     */
    @Override
    public int deleteMcDatabaseByIds(Long[] ids)
    {
        return mcDatabaseMapper.deleteMcDatabaseByIds(ids);
    }

    /**
     * 删除数据库连接信息信息
     *
     * @param id 数据库连接信息主键
     * @return 结果
     */
    @Override
    public int deleteMcDatabaseById(Long id)
    {
        return mcDatabaseMapper.deleteMcDatabaseById(id);
    }

    @Override
    public void test(McDatabase mcDatabase) throws ClassNotFoundException, SQLException {
        Connection conn = null;
        try {
            Class.forName(mcDatabase.getJdbcDriver());
            conn = DriverManager.getConnection(mcDatabase.getJdbcUrl(), mcDatabase.getUsername(), mcDatabase.getPassword());
            System.out.println("连接成功: " + conn);
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }

    @Override
    public List<DbProperty> checkDbProperties(McDatabase mcDatabase) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        List<DbProperty> properties = new ArrayList<>();
        try {
            Class.forName(mcDatabase.getJdbcDriver());
            conn = DriverManager.getConnection(mcDatabase.getJdbcUrl(), mcDatabase.getUsername(), mcDatabase.getPassword());
            stmt = conn.createStatement();
            rs = stmt.executeQuery("select VERSION()");
            if (rs.next()) {
                DbProperty property = new DbProperty("version", "版本", rs.getString(1), "success", "");
                properties.add(property);
            }
            rs = stmt.executeQuery("select variable_value from performance_schema.global_variables where variable_name = 'basedir'");
            if (rs.next()) {
                DbProperty property = new DbProperty("basedir", "安装目录", rs.getString(1), "success", "");
                properties.add(property);
            }
            rs = stmt.executeQuery("select variable_value from performance_schema.global_variables where variable_name = 'datadir'");
            if (rs.next()) {
                DbProperty property = new DbProperty("datadir", "数据目录", rs.getString(1), "success", "");
                properties.add(property);
            }
            rs = stmt.executeQuery("select variable_value from performance_schema.global_variables where variable_name = 'log_bin'");
            if (rs.next()) {
                DbProperty property = new DbProperty("log_bin", "是否开启binlog", rs.getString(1), "success", "");
                properties.add(property);
            }
            rs = stmt.executeQuery("select variable_value from performance_schema.global_variables where variable_name = 'binlog_format'");
            if (rs.next()) {
                DbProperty property = new DbProperty("binlog_format", "binlog_format", rs.getString(1), "success", "");
                properties.add(property);
            }
            rs = stmt.executeQuery("select variable_value from performance_schema.global_variables where variable_name = 'binlog_row_image'");
            if (rs.next()) {
                DbProperty property = new DbProperty("binlog_row_image", "binlog_row_image", rs.getString(1), "success", "");
                properties.add(property);
            }
            rs = stmt.executeQuery("select variable_value from performance_schema.global_variables where variable_name = 'expire_logs_days'");
            if (rs.next()) {
                DbProperty property = new DbProperty("expire_logs_days", "日志保留天数", rs.getString(1), "success", "");
                properties.add(property);
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return properties;
    }
}
