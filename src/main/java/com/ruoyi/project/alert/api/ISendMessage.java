package com.ruoyi.project.alert.api;

import java.util.List;

public interface ISendMessage {
    /**
     * 发送短信
     *
     * @param phoneNumbers  电话号码列表
     * @param message        短信内容
     * @return 是否发送成功
     */
    boolean sendSMS(List<String> phoneNumbers, String message);
}