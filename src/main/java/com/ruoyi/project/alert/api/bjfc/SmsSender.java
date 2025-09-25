package com.ruoyi.project.alert.api.bjfc;

import cn.hutool.crypto.digest.SM3;
import cn.hutool.crypto.symmetric.SM4;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import org.apache.commons.codec.binary.Base64;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.nio.charset.StandardCharsets;
import java.security.Security;
import java.util.*;

public class SmsSender {
    private static final String TOKEN_URL = "http://192.168.7.23/dhccam/token/generate?grant_type=api_credentials";
    private static final String SMS_URL = "http://192.168.7.23/dhccam/gateway/index";
    private static final String APP_ID = "285feb72-b66d-b0fd-c7ed-9420c9823e5c";
    private static final String APP_KEY = "b6bc0f2dadc9d8ba515e9e662e5e8cc5"; // Replace with actual appKey
    private static final String SM4_KEY = "YDxOXy4enWWoeR1*";
    private static final String SM4_IV = "0102030405060708";
    private static final String SIGN_KEY = "mdZSCpsCQUQWQq@7";
    private static final String TOKEN_TYPE = "api_credentials";
    private static final String METHOD = "messageCenter.gateway.send";
    private static final String VERSION = "v1.0";

    static {
        Security.addProvider(new BouncyCastleProvider());
    }

    /**
     * Send SMS to multiple phone numbers
     * @param phoneNumbers List of phone numbers
     * @param content SMS content
     * @param encrypt Whether to encrypt biz_content
     * @return API response as JSONObject
     * @throws Exception if an error occurs
     */
    public JSONObject sendSms(List<String> phoneNumbers, String content, boolean encrypt) throws Exception {
        // Validate input
        if (phoneNumbers == null || phoneNumbers.isEmpty()) {
            throw new IllegalArgumentException("Phone numbers list cannot be null or empty");
        }
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("SMS content cannot be null or empty");
        }

        // Get token
        String token = getToken();

        // Build business content
        JSONObject bizContent = buildBizContent(phoneNumbers, content);

        // Build request parameters
        Map<String, Object> params = new HashMap<>();
        params.put("token_type", TOKEN_TYPE);
        params.put("token", token);
        params.put("method", METHOD);
        params.put("version", VERSION);
        params.put("app_id", APP_ID);
        //params.put("nonce_str", generateNonceStr());
        params.put("nonce_str", "1");

        if (encrypt) {
            params.put("biz_content", encryptBizContent(bizContent.toJSONString()).toUpperCase());
        } else {
            params.put("biz_content", bizContent);
        }
        String body = bizContent.get("body").toString();
        params.put("sign", generateSign(params, body).toUpperCase());

        System.out.println("Request parameters: " + JSON.toJSONString(params));

        // Send request
        JSONObject response = sendRequest(params);
        System.out.println("Response: " + response.toJSONString());

        String code = response.getString("code");
        if (!"10000".equals(code)) {
            throw new Exception("SMS sending failed: " + response.getString("msg"));
        }

        return response;
    }

    /**
     * Get access token from the server
     * @return access token
     * @throws Exception if an error occurs
     */
    private String getToken() throws Exception {
        CloseableHttpClient client = HttpClients.createDefault();
        HttpGet httpGet = new HttpGet(TOKEN_URL);
        String auth = Base64.encodeBase64String((APP_ID + ":" + APP_KEY).getBytes(StandardCharsets.UTF_8));
        httpGet.setHeader("Authorization", auth);

        try (CloseableHttpResponse response = client.execute(httpGet)) {
            if (response.getStatusLine().getStatusCode() != 200) {
                throw new Exception("Failed to get token, HTTP status: " + response.getStatusLine().getStatusCode());
            }

            String result = EntityUtils.toString(response.getEntity());
            if (result == null || result.trim().isEmpty()) {
                throw new Exception("Empty response received from token service");
            }

            JSONObject json = JSON.parseObject(result);
            String token = json.getString("access_token");
            Integer remainTime = json.getInteger("remain_time");

            if (token == null || token.trim().isEmpty()) {
                throw new Exception("No access token found in response");
            }

            if (remainTime == null || remainTime <= 0) {
                System.out.println("Warning: Invalid or missing remain_time in token response");
            }

            return token;
        } catch (Exception e) {
            throw new Exception("Failed to retrieve token: " + e.getMessage(), e);
        } finally {
            client.close();
        }
    }

    private JSONObject buildBizContent(List<String> phoneNumbers, String content) {
        JSONObject bizContent = new JSONObject();
        JSONObject body = new JSONObject();
        body.put("message_ids", Collections.singletonList("BJFC.sms_client.sjcj"));
        JSONObject params = new JSONObject();
        params.put("content", content);
        body.put("params", params);
        body.put("type", "1");
        JSONObject target = new JSONObject();
        target.put("sms", phoneNumbers); // Use the list of phone numbers directly
        body.put("target", target);
        bizContent.put("body", body);
        return bizContent;
    }

    private String encryptBizContent(String content) {
        SM4 sm4 = new SM4(cn.hutool.crypto.Mode.CBC, cn.hutool.crypto.Padding.PKCS5Padding,
                SM4_KEY.getBytes(StandardCharsets.UTF_8), SM4_IV.getBytes(StandardCharsets.UTF_8));
        return sm4.encryptHex(content);
    }

    private String generateNonceStr() {
        return UUID.randomUUID().toString().replaceAll("-", "");
    }

    private String generateSign(Map<String, Object> params, String body) {
        TreeMap<String, Object> sortedMap = new TreeMap<>(params);
        // Remove biz_content if present, as we will use body instead
        sortedMap.remove("biz_content");
        sortedMap.put("body", body);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : sortedMap.entrySet()) {
            if ("sign".equals(entry.getKey())) {
                continue;
            }
            Object value = entry.getValue();
            String valueStr = value instanceof String ? (String) value : JSON.toJSONString(value);
            sb.append(entry.getKey()).append("=").append(valueStr).append("&");
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append(SIGN_KEY);
        System.out.println("Sign string before hashing: " + sb.toString());
        SM3 sm3 = new SM3();
        return sm3.digestHex(sb.toString());
    }

    /**
     * Send HTTP request to SMS service
     * @param params request parameters
     * @return response as JSONObject
     * @throws Exception if an error occurs
     */
    private JSONObject sendRequest(Map<String, Object> params) throws Exception {
        CloseableHttpClient client = HttpClients.createDefault();
        HttpPost httpPost = new HttpPost(SMS_URL);
        httpPost.setHeader("Content-Type", "application/json");

        String json = JSON.toJSONString(params);
        httpPost.setEntity(new StringEntity(json, StandardCharsets.UTF_8));

        try (CloseableHttpResponse response = client.execute(httpPost)) {
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode != 200) {
                throw new Exception("SMS service request failed, HTTP status: " + statusCode);
            }

            String result = EntityUtils.toString(response.getEntity());
            if (result == null || result.trim().isEmpty()) {
                throw new Exception("Empty response received from SMS service");
            }

            JSONObject jsonResponse = JSON.parseObject(result);
            if (jsonResponse == null) {
                throw new Exception("Invalid JSON response from SMS service");
            }

            return jsonResponse;
        } catch (Exception e) {
            throw new Exception("Failed to send SMS request: " + e.getMessage(), e);
        } finally {
            client.close();
        }
    }

    /**
     * Main method for testing
     */
    public static void main(String[] args) {
        try {
            SmsSender sender = new SmsSender();
            JSONObject result1 = sender.sendSms(
                    Collections.singletonList("电话号码"),
                    "5",
                    true
            );
            System.out.println("Encrypted sending result: ");
            System.out.println("Code: " + result1.getString("code"));
            System.out.println("Message: " + result1.getString("msg"));
            System.out.println("Data: " + result1.getString("data"));
        } catch (Exception e) {
            System.err.println("Error sending SMS: " + e.getMessage());
            e.printStackTrace();
        }
    }
}