package com.ruoyi.project.dbz.domain;

import java.util.HashMap;

public class DbzCreateResponse {
    private HashMap<String, String> propertyMap;
    private HashMap<String, String> othersMap;
    private HashMap<String, Boolean> isRequiredMap;

    public void addProperty(String key, String value) {
        if (propertyMap == null) {
            propertyMap = new HashMap<>();
        }
        propertyMap.put(key, value);
    }

    public void addOthers(String key, String value) {
        if (othersMap == null) {
            othersMap = new HashMap<>();
        }
        othersMap.put(key, value);
    }

    public void addOthersIfExists(String key, String value) {
        if (othersMap == null) {
            othersMap = new HashMap<>();
        }
        othersMap.put(key, value);
    }

    public void setRequired(String key, Boolean isRequired) {
        if (isRequiredMap == null) {
            isRequiredMap = new HashMap<>();
        }
        isRequiredMap.put(key, isRequired);
    }

    public HashMap<String, String> getPropertyMap() {
        return propertyMap;
    }

    public void setPropertyMap(HashMap<String, String> propertyMap) {
        this.propertyMap = propertyMap;
    }

    public HashMap<String, String> getOthersMap() {
        return othersMap;
    }

    public void setOthersMap(HashMap<String, String> othersMap) {
        this.othersMap = othersMap;
    }

    public HashMap<String, Boolean> getIsRequiredMap() {
        return isRequiredMap;
    }

    public void setIsRequiredMap(HashMap<String, Boolean> isRequiredMap) {
        this.isRequiredMap = isRequiredMap;
    }
}
