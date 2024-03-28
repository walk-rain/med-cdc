package com.ruoyi.project.dbz.v1.oracle;

public class User {
    private Long dbId;
    private String userName;
    private String defaultTablespace;
    private String usedSpaceMB;
    private int pageNum;
    private int pageSize;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getDefaultTablespace() {
        return defaultTablespace;
    }

    public void setDefaultTablespace(String defaultTablespace) {
        this.defaultTablespace = defaultTablespace;
    }

    public String getUsedSpaceMB() {
        return usedSpaceMB;
    }

    public void setUsedSpaceMB(String usedSpaceMB) {
        this.usedSpaceMB = usedSpaceMB;
    }

    public Long getDbId() {
        return dbId;
    }

    public void setDbId(Long dbId) {
        this.dbId = dbId;
    }

    public int getPageNum() {
        return pageNum;
    }

    public void setPageNum(int pageNum) {
        this.pageNum = pageNum;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }
}
