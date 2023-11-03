package com.ruoyi.project.dbz.domain;

public class DbProperty {
    private String key;
    private String name;

    private String value;

    private String tip;

    private String msg;

    public DbProperty() {
    }

    public DbProperty(String key, String name, String value, String tip, String msg) {
        this.key = key;
        this.name = name;
        this.value = value;
        this.tip = tip;
        this.msg = msg;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
