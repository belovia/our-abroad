package ru.belov.ourabroad.api.usecases.get.profile;

import java.util.Set;

/**
 * Сценарий чтения профиля текущего пользователя.
 * См. openspec/docs/ssot/identity.md и openspec/docs/ssot/http-and-errors.md.
 */
public interface GetMyProfileUseCase {

    /** Возвращает профиль текущего пользователя. */
    Response execute();

    /** Исход чтения: флаг успеха, сообщение и поля профиля. */
    record Response(
            boolean success,
            String message,
            String userId,
            String displayName,
            String avatarUrl,
            String bio,
            String country,
            String city,
            Set<String> languages
    ) {
    }
}
