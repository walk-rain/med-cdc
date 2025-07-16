package com.ruoyi.project.alert.api.sender;

import com.ruoyi.project.alert.api.ISendMessage;
import com.ruoyi.project.alert.api.bjyy.soap.SMSWebService;
import com.ruoyi.project.alert.api.bjyy.soap.SMSWebServiceSoap;

import java.util.List;

public class MessageSenderBJYY implements ISendMessage {
    @Override
    public boolean sendSMS(List<String> phoneNumbers, String message) {
        SMSWebService smsWebService = new SMSWebService();
        SMSWebServiceSoap smsWebServiceSoap = smsWebService.getSMSWebServiceSoap();

        for (String number : phoneNumbers) {
            if (number.length() == 11) {
                System.out.println("send to phone: " + number);
                String contentXML = "<Request><SMSType>HIS</SMSType><Phone>" + number + "</Phone><Content>" + message + "</Content></Request>";
                System.out.println("request: " + contentXML);
                String response = smsWebServiceSoap.smsService("SMS001", contentXML);
                System.out.println("response: " + response);
            }
        }

        return true;
    }
}