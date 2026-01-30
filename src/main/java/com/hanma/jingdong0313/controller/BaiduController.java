package com.hanma.jingdong0313.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.hanma.jingdong0313.utils.IpCommonUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/baidu")
@Slf4j
public class BaiduController {
    // 服务器端AK
    private static final String BAIDU_AK = "z3ezwmMOFIKOnpx70q8UlrjQ8msDd4wx";
    // 百度地图IP定位API
    private static final String BAIDU_IP_LOCATION_URL = "http://api.map.baidu.com/location/ip?ip=%s&ak=%s&coor=bd09ll";

    // 后端接口（供测试工具调用）
    @GetMapping("/address")
    public String address(HttpServletRequest request) {

        // 1. 调用工具类获取用户真实IP
        // 1. 自动获取有效公网IP（本地访问→主动查询，外网访问→解析请求头）
        String publicIp = IpCommonUtils.getEffectivePublicIp(request);
        log.info("获取到用户IP：{}", publicIp);

        // 2. 校验IP是否有效
        if (IpCommonUtils.isLocalIp(publicIp) || !IpCommonUtils.isValidIp(publicIp)) {
            log.error("未获取到有效公网IP，当前IP：{}", publicIp);
            return "{\"status\":-2,\"msg\":\"未获取到有效公网IP\",\"ip\":" + publicIp + "}";
        }

        // 3. 调用百度地图API获取地址
        OkHttpClient client = new OkHttpClient();
        String requestUrl = String.format(BAIDU_IP_LOCATION_URL, publicIp, BAIDU_AK);
        Request okRequest = new Request.Builder().url(requestUrl).build();

        try (Response response = client.newCall(okRequest).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                String result = response.body().string();
                log.info("百度地图返回结果：{}", result);
                // 格式化JSON（带缩进，浏览器直接显示清晰结构）
                Object jsonObj = JSON.parse(result);
                String formattedJson = JSON.toJSONString(jsonObj, SerializerFeature.PrettyFormat);
                return formattedJson;// 直接返回JSON给浏览器
            } else {
                log.error("百度地图API调用失败，响应码：{}", response.code());
                return "{\"status\":-1,\"msg\":\"百度地图API调用失败\",\"responseCode\":" + response.code() + "}";
            }
        } catch (IOException e) {
            log.error("调用百度地图API异常", e);
            return "{\"status\":-1,\"msg\":\"获取地址失败：" + e.getMessage() + "\"}";
        }
    }
    }

    // 核心方法：根据IP调用百度API获取地址
//    private String getAddressByIp(String ip) {
//        OkHttpClient client = new OkHttpClient();
//        String requestUrl = String.format(BAIDU_IP_LOCATION_URL, ip, BAIDU_AK);
//        Request request = new Request.Builder().url(requestUrl).build();
//
//        try (Response response = client.newCall(request).execute()) {
//            if (response.isSuccessful() && response.body() != null) {
//                String result = response.body().string();
//                log.info("百度地图返回结果：\n{}", result);
//                return result;
//            }
//        } catch (IOException e) {
//            log.error("调用百度API失败", e);
//            return "{\"status\":-1,\"msg\":\"获取地址失败：" + e.getMessage() + "\"}";
//        }
//        return "{\"status\":-1,\"msg\":\"请求失败\"}";
//    }

    // 纯后端测试：直接运行main方法验证
//    public static void main(String[] args) {
//        BaiduController controller = new BaiduController();
//        // 测试IP：填你的公网IP（必须是公网，内网IP定位不到）
//        String testIp = "60.208.146.199";
//        // 调用方法并打印结果
//        String addressResult = controller.getAddressByIp(testIp);
//        System.out.println("===== 后端测试结果 =====");
//        System.out.println(addressResult);
//    }
