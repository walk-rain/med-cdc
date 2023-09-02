package com.ruoyi.project.dbz.config;

public class DbzConstant {
    public enum PropertyGroup {
        CONNECTOR, COMMON, TRANSFORM, PREDICATE, ERROR_HANDLE, TOPIC, GENERAL, ADDITIONAL;
    };

    public static void main(String[] args) {
        int i = PropertyGroup.CONNECTOR.ordinal();
        System.out.println(i);
    }
}