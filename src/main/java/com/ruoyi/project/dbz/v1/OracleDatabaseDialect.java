package com.ruoyi.project.dbz.v1;

import com.ruoyi.project.dbz.v1.oracle.DbaFile;
import com.ruoyi.project.dbz.v1.oracle.LogConfig;
import com.ruoyi.project.dbz.v1.oracle.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OracleDatabaseDialect extends GeneralDatabaseDialect {
    protected final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Override
    public Version getVersion(Connection conn) {
        String query = "SELECT * FROM v$version WHERE banner LIKE 'Oracle%'";
        try (Statement statement = conn.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            if (resultSet.next()) {
                String versionStr = resultSet.getString("banner");
                logger.info("Oracle Database Version: " + versionStr);

                Version version = new Version();
                version.setDbType("Oracle");
                version.setFullName(versionStr);
                version.setShortName(extractSimplifiedVersion(versionStr));
                return version;
            } else {
                logger.warn("Failed to retrieve Oracle Database version.");
            }
        } catch (SQLException e) {
            logger.error("Failed to retrieve Oracle Database version.", e);
        }
        return null;
    }

    public LogConfig getLogConfig(Connection conn) {
        String query = "SELECT LOG_MODE, supplemental_log_data_min min,\n" +
                "       supplemental_log_data_pk pk,\n" +
                "       supplemental_log_data_ui ui,\n" +
                "       supplemental_log_data_fk fk,\n" +
                "       supplemental_log_data_all allc\n" +
                " FROM v$database";
        try (Statement statement = conn.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            if (resultSet.next()) {
                String logMode = resultSet.getString("LOG_MODE");
                logger.info("Oracle Database log mode: " + logMode);

                LogConfig logConfig = new LogConfig();
                logConfig.setLogMode(resultSet.getString("LOG_MODE"));
                logConfig.setLogMin(resultSet.getString("min"));
                logConfig.setLogPK(resultSet.getString("pk"));
                logConfig.setLogUI(resultSet.getString("ui"));
                logConfig.setLogPK(resultSet.getString("fk"));
                logConfig.setLogALL(resultSet.getString("allc"));
                return logConfig;
            } else {
                logger.warn("Failed to retrieve Oracle Database log configuration.");
            }
        } catch (SQLException e) {
            logger.error("Failed to retrieve Oracle Database log configuration.", e);
        }
        return null;
    }

    public List<User> getUserList(Connection conn, int pageNum, int pageSize) {
        String query = "SELECT * FROM (\n" +
                "    SELECT\n" +
                "        u.username AS user_name,\n" +
                "        u.default_tablespace AS default_tablespace,\n" +
                "        ROUND(NVL(SUM(s.bytes) / 1024 / 1024, 0), 2) AS used_space_mb,\n" +
                "        ROW_NUMBER() OVER (ORDER BY u.username) AS rnum\n" +
                "    FROM\n" +
                "        dba_users u\n" +
                "    LEFT JOIN\n" +
                "        dba_segments s ON u.username = s.owner\n" +
                "    GROUP BY\n" +
                "        u.username, u.default_tablespace\n" +
                ")\n" +
                "WHERE rnum BETWEEN " + ((pageNum-1)*pageSize+1) + " AND " + (pageNum*pageSize);
        System.out.println(query);
        List<User> userList = new ArrayList<>();
        try (Statement statement = conn.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {
                User user = new User();
                user.setUserName(resultSet.getString("USER_NAME"));
                user.setDefaultTablespace(resultSet.getString("DEFAULT_TABLESPACE"));
                user.setUsedSpaceMB(resultSet.getString("USED_SPACE_MB"));
                userList.add(user);
            }
        } catch (SQLException e) {
            logger.error("Failed to retrieve Oracle Database log configuration.", e);
        }
        return userList;
    }

    public int getUserCount(Connection conn) {
        String query = "select count(*) from dba_users";
        try (Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            logger.error("Failed to get user count.", e);
        }
        return 0;
    }

    public List<DbaFile> getDbaFileList(Connection conn, int pageNum, int pageSize) {
        String query = "SELECT * FROM (\n" +
                "\tSELECT\n" +
                "\t\tB.FILE_NAME,\n" +
                "\t\tB.TABLESPACE_NAME,\n" +
                "\t\tB.BYTES / 1024 / 1024 total_space_mb,\n" +
                "\t\t(B.BYTES-SUM(NVL(A.BYTES, 0)))/ 1024 / 1024 used_space_mb,\n" +
                "\t\tSUBSTR((B.BYTES-SUM(NVL(A.BYTES, 0)))/(B.BYTES)* 100, 1, 5) used_percent,\n" +
                "\t\tROW_NUMBER() OVER (\n" +
                "\t\tORDER BY B.TABLESPACE_NAME) AS rnum\n" +
                "\tFROM DBA_FREE_SPACE A, DBA_DATA_FILES B\n" +
                "\tWHERE A.FILE_ID = B.FILE_ID\n" +
                "\tGROUP BY B.TABLESPACE_NAME, B.FILE_NAME, B.BYTES\n" +
                "\tORDER BY B.TABLESPACE_NAME\n" +
                ") WHERE rnum BETWEEN " + ((pageNum-1)*pageSize+1) + " AND " + (pageNum*pageSize);
        System.out.println(query);
        List<DbaFile> fileList = new ArrayList<>();
        try (Statement statement = conn.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {
                DbaFile file = new DbaFile();
                file.setFileName(resultSet.getString("FILE_NAME"));
                file.setTablespaceName(resultSet.getString("TABLESPACE_NAME"));
                file.setTotalSpaceMB(resultSet.getString("total_space_mb"));
                file.setUsedSpaceMB(resultSet.getString("used_space_mb"));
                file.setUsedPercent(resultSet.getString("used_percent"));
                fileList.add(file);
            }
        } catch (SQLException e) {
            logger.error("Failed to get dba files.", e);
        }
        return fileList;
    }

    public int getDbaFileCount(Connection conn) {
        String query = "select count(*) from DBA_DATA_FILES";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            logger.error("Failed to get user count.", e);
        }
        return 0;
    }

    private static String extractSimplifiedVersion(String banner) {
        // 使用正则表达式提取版本号
        String regex = "Release\\s(\\d+\\.\\d+\\.\\d+\\.\\d+)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(banner);

        // 如果找到匹配项，返回版本号；否则返回 "Unknown"
        return matcher.find() ? matcher.group(1) : "Unknown";
    }

    public static void main(String[] args) throws SQLException {
        ConnectionManager manager = ConnectionManager.getInstance();
        Connection connection = manager.getConnection("jdbc:oracle:thin:@//192.168.230.128:1521/helowin", "system", "123456");
        OracleDatabaseDialect dialect = new OracleDatabaseDialect();
        System.out.println(dialect.getVersion(connection));
        manager.closeConnection(connection);
    }
}
