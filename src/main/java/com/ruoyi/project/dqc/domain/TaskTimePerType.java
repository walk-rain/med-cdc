package com.ruoyi.project.dqc.domain;

import java.util.List;

public class TaskTimePerType {
    private String batchNo;
    private List<String> typeList;
    private List<Long> timeList;

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public List<String> getTypeList() {
        return typeList;
    }

    public void setTypeList(List<String> typeList) {
        this.typeList = typeList;
    }

    public List<Long> getTimeList() {
        return timeList;
    }

    public void setTimeList(List<Long> timeList) {
        this.timeList = timeList;
    }

    @Override
    public String toString() {
        return "TaskTimePerType{" +
                "batchNo='" + batchNo + '\'' +
                ", typeList=" + typeList +
                ", timeList=" + timeList +
                '}';
    }
}
