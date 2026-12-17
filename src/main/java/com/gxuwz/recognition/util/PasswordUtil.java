package com.gxuwz.recognition.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * 密码工具：SHA-256("recognition$" + 明文)，与 sql/init.sql 中预置的散列值保持一致。
 */
public final class PasswordUtil {

    private static final String SALT_PREFIX = "recognition$";

    private PasswordUtil() {
    }

    public static String hash(String rawPassword) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest((SALT_PREFIX + rawPassword).getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(bytes.length * 2);
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("当前 JDK 不支持 SHA-256", e);
        }
    }

    public static boolean matches(String storedHash, String rawPassword) {
        return storedHash != null && storedHash.equalsIgnoreCase(hash(rawPassword));
    }
}
