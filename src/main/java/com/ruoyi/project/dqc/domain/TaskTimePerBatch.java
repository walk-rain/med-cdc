package com.ruoyi.project.dqc.domain;

import java.util.List;

public class TaskTimePerBatch {
    private String batchNo;
    private List<Integer> tableList;
    private List<Long> timeList;

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public List<Integer> getTableList() {
        return tableList;
    }

    public void setTableList(List<Integer> tableList) {
        this.tableList = tableList;
    }

    public List<Long> getTimeList() {
        return timeList;
    }

    public void setTimeList(List<Long> timeList) {
        this.timeList = timeList;
    }

    @Override
    public String toString() {
        return "TaskTimePerBatch{" +
                "batchNo='" + batchNo + '\'' +
                ", tableList=" + tableList +
                ", timeList=" + timeList +
                '}';
    }
}
