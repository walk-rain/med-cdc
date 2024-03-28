package com.ruoyi.project.dbz.v1.oracle;

public class DbaFile {
    private String fileName;
    private String tablespaceName;
    private String totalSpaceMB;
    private String usedSpaceMB;
    private String usedPercent;

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getTablespaceName() {
        return tablespaceName;
    }

    public void setTablespaceName(String tablespaceName) {
        this.tablespaceName = tablespaceName;
    }

    public String getTotalSpaceMB() {
        return totalSpaceMB;
    }

    public void setTotalSpaceMB(String totalSpaceMB) {
        this.totalSpaceMB = totalSpaceMB;
    }

    public String getUsedSpaceMB() {
        return usedSpaceMB;
    }

    public void setUsedSpaceMB(String usedSpaceMB) {
        this.usedSpaceMB = usedSpaceMB;
    }

    public String getUsedPercent() {
        return usedPercent;
    }

    public void setUsedPercent(String usedPercent) {
        this.usedPercent = usedPercent;
    }
}
