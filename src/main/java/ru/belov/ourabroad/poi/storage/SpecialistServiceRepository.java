package ru.belov.ourabroad.poi.storage;

import ru.belov.ourabroad.core.domain.SpecialistService;

import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Хранение {@link ru.belov.ourabroad.core.domain.SpecialistService}: поиск, сохранение, обновление, удаление.
 * См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/specialists.md.
 */
public interface SpecialistServiceRepository {

    /** Ищет услугу по идентификатору. */
    Optional<SpecialistService> findById(String id);

    /** Возвращает услуги профиля специалиста. */
    Set<SpecialistService> findBySpecialistProfileId(String specialistId);

    /** Сохраняет услугу. */
    void save(SpecialistService service);

    /** Обновляет услугу; {@code true}, если операция выполнена. */
    boolean update(SpecialistService service);

    /** Удаляет услугу; {@code true}, если строка найдена и удалена. */
    boolean deleteById(String id);

    /** Проверяет, существует ли услуга. */
    boolean existsById(String id);
}
