package ru.belov.ourabroad.api.usecases.services.profile;

import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.core.domain.Profile;

/**
 * Шаги над профилем пользователя через {@code ProfileRepository}.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md.
 */
public interface ProfileService {

    /** Создаёт пустой профиль для нового пользователя. */
    void saveEmpty(String userId, Context context);

    /** Находит профиль пользователя; при отсутствии фиксирует ошибку в {@code Context}. */
    Profile findByUserId(String userId, Context context);

    /** Сохраняет изменения профиля. */
    void update(Profile profile, Context context);
}
