package me.yangjun.study.catbook.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Sha1Utils {

    public static String sha1(String input) {
        try {
            // 获取 SHA-1 算法实例
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            // 计算哈希，得到字节数组
            byte[] hashBytes = md.digest(input.getBytes(StandardCharsets.UTF_8));
            // 将字节数组转换为十六进制字符串
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                // 将每个字节转为两位十六进制
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            // SHA-1 算法在 Java 中总是可用，但为了完整性仍捕获异常
            throw new RuntimeException("SHA-1 algorithm not found", e);
        }
    }
}
