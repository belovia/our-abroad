package ru.belov.ourabroad.core.domain;

import ru.belov.ourabroad.core.domain.Reputation;

/**
 * Фабрика {@code Reputation}: восстановление из БД и начальное состояние.
 * См. openspec/docs/ssot/reputation.md.
 */
public final class ReputationFactory {

    private ReputationFactory() {}

    /** Восстанавливает репутацию из сохранённых значений. */
    public static Reputation fromDb(
            String userId,
            int score,
            int level
    ) {
        return Reputation.create(
                userId,
                score,
                level
        );
    }

    /** Создаёт начальную репутацию нового пользователя. */
    public static Reputation initial(String userId) {
        return Reputation.create(
                userId,
                0,
                1
        );
    }
}