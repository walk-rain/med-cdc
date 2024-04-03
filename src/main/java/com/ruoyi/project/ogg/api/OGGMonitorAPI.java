package com.ruoyi.project.ogg.api;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OGGMonitorAPI {
  private static final String SELECT_CHECKPOINTS_QUERY = "SELECT * FROM %s";

  public static void main(String[] args) {

  }

  public List<CheckPoint> getCheckpoints(Connection conn, String checkPointTable) {
    List<CheckPoint> cpList = new ArrayList<>();

    if (conn != null) {
      String query = String.format(SELECT_CHECKPOINTS_QUERY, checkPointTable);

      try (PreparedStatement stmt = conn.prepareStatement(query);
           ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
          CheckPoint cp = mapResultSetToCheckPoint(rs);
          cpList.add(cp);
        }
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }

    return cpList;
  }

  private CheckPoint mapResultSetToCheckPoint(ResultSet rs) throws SQLException {
    CheckPoint cp = new CheckPoint();
    cp.setGroupName(rs.getString("GROUP_NAME"));
    cp.setGroupKey(rs.getLong("GROUP_KEY"));
    cp.setSeqNo(rs.getLong("SEQNO"));
    cp.setRba(rs.getLong("RBA"));
    cp.setAuditTS(rs.getString("AUDIT_TS"));
    cp.setCreateTS(rs.getTimestamp("CREATE_TS"));
    cp.setLastUpdateTS(rs.getTimestamp("LAST_UPDATE_TS"));
    cp.setCurrentDIR(rs.getString("CURRENT_DIR"));
    cp.setLogBSN(rs.getString("LOG_BSN"));
    cp.setLogCSN(rs.getString("LOG_CSN"));
    cp.setLogXID(rs.getString("LOG_XID"));
    cp.setLogCmpltCSN(rs.getString("LOG_CMPLT_CSN"));
    cp.setLogCmpltXIDs(rs.getString("LOG_CMPLT_XIDS"));
    cp.setVersion(rs.getInt("VERSION"));
    return cp;
  }
}
