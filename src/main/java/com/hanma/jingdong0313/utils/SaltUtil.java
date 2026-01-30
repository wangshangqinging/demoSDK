package com.hanma.jingdong0313.utils;

import java.util.Random;
/**
* 盐生成工具类
*/
public class SaltUtil {
    // 盐的字符库（数字+大小写字母，避免特殊字符）
    private static final String CHAR_POOL = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final Random RANDOM = new Random();

    /**
     * 生成指定长度的随机盐
     * @param length 盐的长度（建议8）
     */
    public static String generateSalt(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            // 随机从字符库选一个字符
            sb.append(CHAR_POOL.charAt(RANDOM.nextInt(CHAR_POOL.length())));
        }
        return sb.toString();
    }

    // 简化版：直接生成8位盐
    public static String generateSalt() {
        return generateSalt(8);
    }
}
