package ru.belov.ourabroad.poi.storage;

import ru.belov.ourabroad.core.domain.Profile;

import java.util.Optional;

/**
 * Хранение {@code Profile}: поиск по пользователю, сохранение и обновление.
 * См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/identity.md.
 */
public interface ProfileRepository {

    /** Ищет профиль по идентификатору пользователя. */
    Optional<Profile> findByUserId(String userId);

    /** Сохраняет профиль (вставка или обновление). */
    void save(Profile profile);

    /** Обновляет профиль. */
    boolean update(Profile profile);
}
