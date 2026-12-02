package ru.belov.ourabroad.api.usecases.change.profile;

import java.util.Set;

/**
 * Сценарий обновления профиля текущего пользователя.
 * См. openspec/docs/ssot/identity.md и openspec/docs/ssot/http-and-errors.md.
 */
public interface UpdateMyProfileUseCase {

    /** Валидирует поля профиля и сохраняет изменения. */
    Response execute(Request request);

    /** Входные данные обновления профиля. */
    record Request(
            String displayName,
            String avatarUrl,
            String bio,
            String country,
            String city,
            Set<String> languages
    ) {
    }

    /** Исход обновления: флаг успеха, сообщение и поля профиля. */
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
