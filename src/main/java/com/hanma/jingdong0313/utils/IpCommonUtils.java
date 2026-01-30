package com.hanma.jingdong0313.utils;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.util.StringUtils;

import java.io.IOException;

/**
 * IP工具类：自动获取本机公网IP（本地访问时）、解析用户IP（外网访问时）
 */
@Slf4j
public class IpCommonUtils {

    // 第三方免费IP查询接口（优先级：ipify > icanhazip > ifconfig.me）
    private static final String[] PUBLIC_IP_APIS = {
            "https://api.ipify.org",
            "https://icanhazip.com",
            "https://ifconfig.me/ip"
    };

    /**
     * 核心方法：获取有效公网IP（本地访问→主动查询，外网访问→解析请求头）
     */
    public static String getEffectivePublicIp(HttpServletRequest request) {
        // 1. 先解析请求头中的IP（适用于外网用户访问）
        String clientIp = parseClientIpFromRequest(request);
        log.info("解析到客户端IP：{}", clientIp);

        // 2. 判断是否是本地访问（127.0.0.1/localhost/内网IP）
        if (isLocalIp(clientIp)) {
            log.info("检测到本地访问，主动获取本机公网IP");
            return getLocalPublicIpByThirdPartyApi();
        }

        // 3. 外网访问：直接返回解析到的公网IP
        return clientIp;
    }

    /**
     * 解析请求头中的客户端IP（兼容代理/Nginx）
     */
    private static String parseClientIpFromRequest(HttpServletRequest request) {
        if (request == null) {
            return "127.0.0.1";
        }

        String ip = request.getHeader("X-Forwarded-For");
        if (!isValidIp(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (!isValidIp(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (!isValidIp(ip)) {
            ip = request.getRemoteAddr();
        }

        // 处理多IP场景，取第一个
        if (StringUtils.hasText(ip) && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }

        return ip;
    }

    /**
     * 主动调用第三方接口获取本机公网IP（本地访问时用）
     */
    private static String getLocalPublicIpByThirdPartyApi() {
        OkHttpClient client = new OkHttpClient();
        // 遍历第三方接口，确保获取成功
        for (String api : PUBLIC_IP_APIS) {
            try {
                Request request = new Request.Builder().url(api).build();
                try (Response response = client.newCall(request).execute()) {
                    if (response.isSuccessful() && response.body() != null) {
                        String publicIp = response.body().string().trim(); // 去空格/换行
                        if (isValidIp(publicIp) && !isLocalIp(publicIp)) {
                            log.info("通过第三方接口{}获取到本机公网IP：{}", api, publicIp);
                            return publicIp;
                        }
                    }
                }
            } catch (IOException e) {
                log.warn("第三方接口{}调用失败，尝试下一个", api, e);
                continue;
            }
        }

        log.error("所有第三方IP接口调用失败，返回空");
        return null;
    }

    /**
     * 判断是否是本地/内网IP
     */
    public static boolean isLocalIp(String ip) {
        return StringUtils.isEmpty(ip)
                || "127.0.0.1".equals(ip)
                || "0:0:0:0:0:0:0:1".equals(ip)
                || ip.startsWith("192.168.")
                || ip.startsWith("172.16.")
                || ip.startsWith("10.");
    }

    /**
     * 判断IP是否有效（非null/非empty/非unknown）
     */
    public static boolean isValidIp(String ip) {
        return StringUtils.hasText(ip) && !"unknown".equalsIgnoreCase(ip);
    }
}
