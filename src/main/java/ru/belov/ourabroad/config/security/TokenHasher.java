package ru.belov.ourabroad.config.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

/**
 * Хэширование сырого refresh-токена перед хранением.
 * См. openspec/docs/ssot/identity.md и openspec/docs/ssot/persistence.md.
 */
public final class TokenHasher {

    private TokenHasher() {
    }

    /** Возвращает SHA-256 хэш токена в hex. */
    public static String sha256Hex(String rawToken) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(rawToken.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 not available", e);
        }
    }
}
