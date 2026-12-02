package ru.belov.ourabroad.config.security;

import java.util.Optional;

/**
 * Доступ к текущему аутентифицированному пользователю из контекста безопасности.
 * См. openspec/docs/ssot/identity.md.
 */
public interface CurrentUserProvider {

    /** Идентификатор текущего пользователя из JWT (обязателен для защищённых эндпоинтов). */
    String requiredUserId();

    /** Идентификатор текущего пользователя, если запрос аутентифицирован. */
    Optional<String> currentUserId();

    /** Принципал текущего пользователя; обязателен для защищённых эндпоинтов. */
    JwtUserPrincipal requiredPrincipal();
}
