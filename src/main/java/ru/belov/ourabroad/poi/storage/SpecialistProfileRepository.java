package ru.belov.ourabroad.poi.storage;

import ru.belov.ourabroad.core.domain.SpecialistProfile;

import java.util.Optional;
/**
 * Хранение {@link ru.belov.ourabroad.core.domain.SpecialistProfile}: поиск, сохранение, обновление, удаление.
 * См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/specialists.md.
 */
public interface SpecialistProfileRepository {

    /** Ищет профиль по идентификатору. */
    Optional<SpecialistProfile> findById(String id);

    /** Ищет профиль по пользователю. */
    Optional<SpecialistProfile> findByUserId(String userId);

    /** Сохраняет профиль. */
    void save(SpecialistProfile profile);

    /** Обновляет профиль; {@code true}, если операция выполнена. */
    boolean update(SpecialistProfile profile);

    /** Удаляет профиль; {@code true}, если строка найдена и удалена. */
    boolean deleteById(String specialistProfileId);
}
