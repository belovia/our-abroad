package ru.belov.ourabroad.api.usecases.change.reputation;

/**
 * Сценарий административного начисления очков репутации.
 * См. openspec/docs/ssot/reputation.md.
 */
public interface AddReputationPointsUseCase {

    /**
     * Начисляет положительное число очков репутации указанному пользователю.
     * Ошибки передаются в {@code Response}, см. openspec/docs/ssot/http-and-errors.md.
     */
    Response execute(Request request);

    /** Запрос: пользователь и число очков. */
    record Request(String userId, int points) {
    }

    /** Результат начисления очков. */
    record Response(String userId, boolean success, String errorMessage) {
    }
}
