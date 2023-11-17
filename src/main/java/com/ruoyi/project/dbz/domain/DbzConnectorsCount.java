package com.ruoyi.project.dbz.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DbzConnectorsCount {
    private Integer total;
    private List<Map<String, Object>> stateCounts;

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public List<Map<String, Object>> getStateCounts() {
        return stateCounts;
    }

    public void setStateCounts(List<Map<String, Object>> stateCounts) {
        this.stateCounts = stateCounts;
    }
}
