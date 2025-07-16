package com.ruoyi.project.alert.api.sender;

import com.ruoyi.project.alert.api.ISendMessage;
import com.ruoyi.project.alert.api.bjfc.SmsSender;

import java.util.List;

public class MessageSenderBJFC implements ISendMessage {
    @Override
    public boolean sendSMS(List<String> phoneNumbers, String message) {
        SmsSender sender = new SmsSender();
        try {
            String result = sender.sendSms(phoneNumbers, message, true);
            return true;
        } catch (Exception e) {
            return false;
            //throw new RuntimeException(e);
        }
    }
}