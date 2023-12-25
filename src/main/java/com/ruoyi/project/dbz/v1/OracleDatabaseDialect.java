package com.ruoyi.project.dbz.v1;

import com.ruoyi.project.dbz.v1.oracle.LogConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
