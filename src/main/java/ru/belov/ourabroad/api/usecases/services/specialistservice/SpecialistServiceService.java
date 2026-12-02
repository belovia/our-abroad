package ru.belov.ourabroad.api.usecases.services.specialistservice;

import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.core.domain.SpecialistService;

import java.util.Set;

/**
 * Шаги над услугой специалиста: поиск, сохранение, обновление, удаление, проверка для записи.
 * Исход ошибки фиксируется в {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
public interface SpecialistServiceService {

    /** Ищет услугу по идентификатору; при отсутствии пишет ошибку в {@code Context}. */
    SpecialistService findById(String serviceId, Context context);
    /** Возвращает услуги профиля специалиста. */
    Set<SpecialistService> findAllById(String specialistProfileId, Context context);
    /** Обновляет услугу. */
    void update(SpecialistService specialistService);

    /** Сохраняет новую услугу, если {@code Context} ещё успешен. */
    void saveNew(SpecialistService specialistService, Context context);

    /** Удаляет услугу по идентификатору; при отсутствии пишет ошибку в {@code Context}. */
    void deleteById(String serviceId, Context context);

    /**
     * Услуга существует, принадлежит профилю специалиста и активна (сценарий booking).
     */
    SpecialistService requireActiveServiceForSpecialist(String serviceId, String specialistProfileId, Context context);
}
