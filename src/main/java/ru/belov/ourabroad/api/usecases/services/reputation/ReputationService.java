package ru.belov.ourabroad.api.usecases.services.reputation;

import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.core.domain.Reputation;

/**
 * Сервис шагов над репутацией пользователя.
 * См. openspec/docs/ssot/reputation.md.
 */
public interface ReputationService {

    /** Проверяет, есть ли запись репутации для пользователя. */
    boolean existsByUserId(String userId);

    /** Ищет репутацию пользователя; при отсутствии записи выставляет ошибку в {@code Context}. */
    Reputation findByUserId(String userId, Context context);

    /** Сохраняет репутацию, если {@code Context} без ошибок. */
    void save(Reputation reputation, Context context);

    /** Обновляет репутацию, если {@code Context} без ошибок. */
    void update(Reputation reputation, Context context);

    /**
     * Начисляет или списывает очки репутации (дельта может быть отрицательной). Ноль — без изменений.
     * Норма: openspec/docs/ssot/reputation.md.
     */
    void addPoints(String userId, int pointsDelta, Context context);
}
