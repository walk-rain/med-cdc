package com.ruoyi.project.alert.api.sender;

import com.ruoyi.project.alert.api.ISendMessage;
import com.ruoyi.project.alert.api.wfrm.soap.PUB0011;
import com.ruoyi.project.alert.api.wfrm.soap.PUB0011Soap;

import java.util.List;

public class MessageSenderWFRM implements ISendMessage {
    @Override
    public boolean sendSMS(List<String> phoneNumbers, String message) {
        // 1. 初始化服务类
        PUB0011 pub0011 = new PUB0011();
        PUB0011Soap pub0011Soap = pub0011.getPUB0011Soap();

        for (String number : phoneNumbers) {
            // 校验手机号长度（简单校验）
            if (number != null && number.length() == 11) {
                System.out.println("正在发送至手机号: " + number);

                // 2. 根据你提供的模板构建 XML 消息体
                // 注意：如果 message 内容中包含 & < > 等特殊字符，建议进行转义处理
                String contentXML = "<Request>\n" +
                        "    <patientId></patientId>\n" +
                        "    <Xmlmessage>" + message + "</Xmlmessage>\n" +
                        "    <bizcode>SMSpublic</bizcode>\n" +
                        "    <apptype>SMS</apptype>\n" +
                        "    <appcode>sms_client</appcode>\n" +
                        "    <userId>" + number + "</userId>\n" +
                        "    <admId></admId>\n" +
                        "    <sourceid></sourceid>\n" +
                        "    <orgid></orgid>\n" +
                        "    <hosId></hosId>\n" +
                        "</Request>";

                System.out.println("发送请求 XML:\n" + contentXML);

                try {
                    // 3. 调用 Web Service 接口
                    String response = pub0011Soap.hipMessageServer("MES0043", contentXML);

                    System.out.println("服务器返回结果: " + response);
                } catch (Exception e) {
                    System.err.println("发送失败，手机号: " + number + "，错误原因: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }

        return true;
    }
}
