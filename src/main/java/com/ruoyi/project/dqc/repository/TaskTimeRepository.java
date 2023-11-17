package com.ruoyi.project.dqc.repository;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.ruoyi.project.dqc.domain.TaskTimePerBatch;
import com.ruoyi.project.dqc.domain.TaskTimePerType;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class TaskTimeRepository {
    public static HashMap<String, Integer> typeMap;
    public static List<String> typeList;
    static {
        typeMap = new HashMap<>(); typeList = new ArrayList<>();
//        typeMap.put("dup_task", 0); typeList.add("dup_task");
        typeMap.put("dup_task_v2", 0); typeList.add("dup_task_v2");
        typeMap.put("table_count", 1); typeList.add("table_count");
        typeMap.put("rule_task", 2); typeList.add("rule_task");
        typeMap.put("rule_after_task", 3); typeList.add("rule_after_task");
        typeMap.put("sql_task", 4); typeList.add("sql_task");
        typeMap.put("table_statistics", 5); typeList.add("table_statistics");
        typeMap.put("rule_statistics", 6); typeList.add("rule_statistics");
        typeMap.put("field_statistics", 7); typeList.add("field_statistics");
        typeMap.put("level_statistics", 8); typeList.add("level_statistics");
    }
    public List<TaskTimePerBatch> getTaskTimeByType(String taskMode, String taskType) {
        if (taskType == null || "".equals(taskType)) {
            taskType = "dup_task_v2";
        }
//        Connection conn = getConnection("10.152.160.66", "59923", "ruoyi-demo", "db_admin", "UQ8r=M=50P=C");
        Connection conn = getConnection("127.0.0.1", "3306", "ruoyi-demo", "root", "123456");

        System.out.println(conn);

        List<String> batchList = getBatchList(conn, taskMode);

        String condition = flatListToStr(batchList, "'");

        List<Integer> tableList = getTableList(conn, condition, taskType);

        List<TaskTimePerBatch> taskTimeList = new ArrayList<>();
        for (String batchNo : batchList) {
            List<Long> timeList = getTaskTimeList(conn, batchNo, tableList, taskType);
            TaskTimePerBatch taskTime = new TaskTimePerBatch();
            taskTime.setBatchNo(batchNo);
            taskTime.setTableList(tableList);
            taskTime.setTimeList(timeList);
            taskTimeList.add(taskTime);
        }

        close(conn, null, null);

        return taskTimeList;
    }

    public List<TaskTimePerType> getTaskTimePerTypeList(String taskMode) {
        Connection conn = getConnection("127.0.0.1", "3306", "ruoyi-demo", "root", "123456");

        List<String> batchList = getBatchList(conn, taskMode);

        String condition = flatListToStr(batchList, "'");

        List<TaskTimePerType> taskTimeList = new ArrayList<>();
        for (String batchNo : batchList) {
            List<Long> timeList = getTaskTimePerType(conn, batchNo);
            TaskTimePerType taskTime = new TaskTimePerType();
            taskTime.setBatchNo(batchNo);
            taskTime.setTypeList(typeList);
            taskTime.setTimeList(timeList);
            taskTimeList.add(taskTime);
        }

        close(conn, null, null);

        return taskTimeList;
    }

    public List<Long> getTaskTimePerType(Connection conn, String batchNo) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Long> taskTimeList = Arrays.asList(0l, 0l, 0l, 0l, 0l, 0l, 0l, 0l, 0l);
        try {
            stmt = conn.prepareStatement("select task_name, sum(duration) as duration FROM dqc_task_log WHERE batch_no = '" +
                    batchNo + "' group by task_name");
            rs = stmt.executeQuery();
            while(rs.next()) {
                String durationStr = rs.getString("duration");
                String taskName = rs.getString("task_name");
                if (typeMap.containsKey(taskName)) {
                    int i = typeMap.get(taskName);
                    taskTimeList.set(i, Long.parseLong(durationStr));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(null, stmt, rs);
        }
        return taskTimeList;
    }

    public static List<Long> getTaskTimeList(Connection conn, String batchNo, List<Integer> tableList, String type) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<Long> taskTimeList = new ArrayList<>();
        int a = 0, b = 0;
        try {
            String sql = "select table_id, duration from dqc_task_log dtl where batch_no = '" +
                    batchNo + "' and task_name = '" + type + "' order by cast(table_id as decimal) asc";
            if ("total".equals(type)) {
                sql = "select table_id, sum(duration) as duration from dqc_task_log where batch_no = '" +
                    batchNo + "' group by table_id order by cast(table_id as decimal) asc";
            }
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            while(rs.next()) {
                String durationStr = rs.getString("duration");
                if ((durationStr==null) || ("".equalsIgnoreCase(durationStr))) continue;
                int tableId = Integer.parseInt(rs.getString("table_id"));
                for (int i = a; i<tableList.size(); i++) {
                    if (tableList.get(i) == tableId) {
                        taskTimeList.add(Long.parseLong(durationStr));
                        a = i + 1;
                        break;
                    } else {
                        taskTimeList.add(null);
                    }
                }
            }

            for (int i = a; i<tableList.size(); i++) {
                taskTimeList.add(null);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(null, stmt, rs);
        }

        return taskTimeList;
    }

    public static List<String> getBatchList(Connection conn, String taskMode) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        List<String> batchList = new ArrayList<>();
        try {
            stmt = conn.prepareStatement("select batch_no from dqc_task_batch_info where `type` = '" + taskMode + "' and status = '1' order by id asc");
            rs = stmt.executeQuery();
            while(rs.next()) {
                batchList.add(rs.getString("batch_no"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(null, stmt, rs);
        }
        return batchList;
    }

    public static List<Integer> getTableList(Connection conn, String condition, String type) {
        List<Integer> tableList = new ArrayList<>();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            String sql = "select * from (select distinct(cast(table_id as DECIMAL)) as table_id from dqc_task_log where batch_no in ("
                    + condition + ") and task_name = '" + type + "') t order by t.table_id asc";
            if ("total".equals(type)) {
                sql = "select * from (select distinct(cast(table_id as DECIMAL)) as table_id from dqc_task_log where batch_no in ("
                    + condition + ")) t order by t.table_id asc";
            }
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            while(rs.next()) {
                tableList.add(rs.getInt("table_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close(null, stmt, rs);
        }
        return tableList;
    }

    public static Connection getConnection(String ip, String port, String database, String user, String password) {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://" + ip + ":" + port + "/" + database + "?useUnicode=true&useSSL=false&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai";
            conn = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }

    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        if (rs!=null) {
            try {
                rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if (stmt!=null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if (conn!=null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static String flatListToStr(List<String> list, String quote) {
        StringBuilder sb = new StringBuilder();
        for (String item : list) {
            sb.append(quote).append(item).append(quote).append(",");
        }
        if (list.size() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        TaskTimeRepository repository = new TaskTimeRepository();
        System.out.println(repository.getTaskTimeByType("init","total"));
    }
}
