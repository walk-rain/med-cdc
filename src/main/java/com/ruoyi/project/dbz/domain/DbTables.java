package com.ruoyi.project.dbz.domain;

import java.util.ArrayList;
import java.util.List;

public class DbTables {
    private int id;
    private String label;
    private List<DbTables> tables;

    public DbTables() {
    }

    public DbTables(int id, String label) {
        this.id = id;
        this.label = label;
    }

    public void addTable(DbTables table) {
        if (tables == null) {
            tables = new ArrayList<>();
        }
        tables.add(table);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<DbTables> getTables() {
        return tables;
    }

    public void setTables(List<DbTables> tables) {
        this.tables = tables;
    }
}
