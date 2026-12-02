package ru.belov.ourabroad.api.usecases.get.reputation;

import ru.belov.ourabroad.core.domain.Reputation;

/**
 * Сценарий чтения репутации текущего пользователя.
 * См. openspec/docs/ssot/reputation.md.
 */
public interface GetReputationByUserIdUseCase {

    /**
     * Возвращает репутацию текущего пользователя.
     * Ошибки передаются в {@code Response}, см. openspec/docs/ssot/http-and-errors.md.
     */
    Response execute(Request request);

    /** Пустой запрос: пользователь берётся из контекста безопасности. */
    record Request() {
    }

    /** Результат чтения репутации. */
    record Response(
            Reputation reputation,
            boolean success,
            String errorMessage
    ) {
    }
}
