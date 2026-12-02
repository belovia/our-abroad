package ru.belov.ourabroad.api.usecases.services.specialistprofile;

import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.core.domain.SpecialistProfile;

/**
 * Шаги над профилем специалиста: поиск, сохранение, обновление, удаление.
 * Исход ошибки фиксируется в {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
public interface SpecialistProfileService {

    /** Ищет профиль по идентификатору; при отсутствии пишет ошибку в {@code Context}. */
    SpecialistProfile findById(String profileId, Context context);

    /** Ищет профиль по пользователю; при отсутствии пишет ошибку в {@code Context}. */
    SpecialistProfile findByUserId(String userId, Context context);

    /** Сохраняет профиль, если {@code Context} ещё успешен. */
    void save(SpecialistProfile profile, Context context);

    /** Обновляет профиль, если {@code Context} ещё успешен. */
    void update(SpecialistProfile profile, Context context);

    /** Удаляет профиль по идентификатору; при отсутствии пишет ошибку в {@code Context}. */
    void delete(String profileId, Context context);
}
