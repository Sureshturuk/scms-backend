package com.scms.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Lightweight password hashing utility used because Spring Security is
 * intentionally excluded from this project. Uses SHA-256. For a real
 * production system you would use BCrypt/Argon2 instead, but those are
 * normally supplied via spring-security-crypto, which we are avoiding here.
 */
public final class PasswordUtil {

    private PasswordUtil() {
    }

    public static String hash(String rawPassword) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(rawPassword.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 algorithm not available", e);
        }
    }

    public static boolean matches(String rawPassword, String hashedPassword) {
        return hash(rawPassword).equals(hashedPassword);
    }
}
