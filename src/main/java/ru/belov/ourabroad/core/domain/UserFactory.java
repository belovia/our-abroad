package ru.belov.ourabroad.core.domain;

import ru.belov.ourabroad.core.enums.UserStatus;
import ru.belov.ourabroad.core.security.AppRoles;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Фабрика {@link User}: новый пользователь и восстановление из БД.
 * См. openspec/docs/ssot/identity.md.
 */
public final class UserFactory {

    private UserFactory() {
    }

    /** Восстанавливает пользователя из строки БД. */
    public static User fromDb(
            String id,
            String email,
            String phone,
            String passwordHash,
            UserStatus status,
            String telegramUsername,
            String whatAppNumber,
            String activity,
            String roles,
            LocalDateTime createdAt,
            LocalDateTime lastLoginAt
    ) {
        return User.create(
                id,
                email,
                phone,
                passwordHash,
                status,
                telegramUsername,
                whatAppNumber,
                activity,
                roles,
                createdAt,
                lastLoginAt
        );
    }

    /** Создаёт активного пользователя с ролью по умолчанию; пароль передаётся уже закодированным. */
    public static User newUser(
            String id,
            String email,
            String phone,
            String passwordHash,
            String telegramUsername,
            String whatAppNumber,
            String activity
    ) {
        Objects.requireNonNull(id);
        Objects.requireNonNull(email);
        Objects.requireNonNull(passwordHash);

        return User.create(
                id,
                email,
                phone,
                passwordHash,
                UserStatus.ACTIVE,
                telegramUsername,
                whatAppNumber,
                activity,
                AppRoles.DEFAULT,
                LocalDateTime.now(),
                null
        );
    }
}
