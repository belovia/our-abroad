package ru.belov.ourabroad.api.usecases.services.auth;

import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.core.domain.User;

/**
 * Проверка email/пароля и статуса пользователя для логина.
 * См. openspec/docs/ssot/identity.md.
 */
public interface AuthService {

    /**
     * Возвращает пользователя при верных учётных данных; иначе пишет ошибку в {@code context}.
     */
    User authenticateByEmailAndPassword(String email, String rawPassword, Context context);
}
