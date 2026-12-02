package ru.belov.ourabroad.api.usecases.services.auth;

import ru.belov.ourabroad.core.domain.Context;

import java.util.Optional;

/**
 * Выпуск, ротация и отзыв refresh-токенов; в БД хранится только хэш.
 * См. openspec/docs/ssot/identity.md и openspec/docs/ssot/persistence.md.
 */
public interface RefreshTokenService {

    /** Создаёт refresh-токен, сохраняет хэш в БД и возвращает сырой токен для клиента. */
    String issueRefreshToken(String userId, String deviceInfo, Context context);

    /** Ротация: удаляет старую запись и выдаёт новый сырой токен; при ошибке фиксирует её в {@code Context}. */
    Optional<RefreshRotationResult> rotateRefreshToken(String rawRefreshToken, Context context);

    /** Отзывает один refresh-токен по его сырому значению. */
    void revokeRefreshToken(String rawRefreshToken, Context context);

    /** Отзывает все refresh-токены пользователя. */
    void revokeAllForUser(String userId, Context context);
}
