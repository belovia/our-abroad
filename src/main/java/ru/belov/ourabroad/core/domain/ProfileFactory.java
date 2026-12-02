package ru.belov.ourabroad.core.domain;

import ru.belov.ourabroad.core.domain.Profile;

import java.util.Set;

/**
 * Фабрика {@link Profile}: пустой профиль, новый профиль и восстановление из БД.
 * См. openspec/docs/ssot/identity.md.
 */
public final class ProfileFactory {

    private ProfileFactory() {}

    /** Создаёт пустой профиль для нового пользователя. */
    public static Profile createEmpty(String userId) {
        return Profile.create(
                userId,
                null,
                null,
                null,
                null,
                null,
                Set.of()
        );
    }

    /** Создаёт профиль с основными полями (без аватара и bio). */
    public static Profile create(
            String userId,
            String displayName,
            String country,
            String city,
            Set<String> languages
    ) {
        return Profile.create(
                userId,
                displayName,
                null,
                null,
                country,
                city,
                languages
        );
    }

    /** Восстанавливает профиль из строки БД. */
    public static Profile fromDb(
            String userId,
            String displayName,
            String avatarUrl,
            String bio,
            String country,
            String city,
            Set<String> languages
    ) {
        return Profile.create(
                userId,
                displayName,
                avatarUrl,
                bio,
                country,
                city,
                languages
        );
    }
}

