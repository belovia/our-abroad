package ru.belov.ourabroad.config.security;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Свойства JWT из конфигурации ({@code app.jwt}): ключ подписи и сроки токенов.
 * См. openspec/docs/ssot/identity.md.
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "app.jwt")
public class JwtProperties {

    /** Ключ HMAC (UTF-8); должен быть достаточно длинным для HS-256. */
    private String secret = "dev";

    private long accessTokenMinutes = 10000;

    private long refreshTokenDays = 300;
}
