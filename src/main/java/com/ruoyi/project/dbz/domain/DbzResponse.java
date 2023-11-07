package com.ruoyi.project.dbz.domain;

import com.ruoyi.framework.web.domain.BaseEntity;

import java.io.Serializable;

public class DbzResponse {
    private boolean isGood;
    private String code;
    private String msg;

    public boolean isGood() {
        return isGood;
    }

    public void setGood(boolean good) {
        isGood = good;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}
