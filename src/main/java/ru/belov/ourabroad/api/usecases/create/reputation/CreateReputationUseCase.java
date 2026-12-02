package ru.belov.ourabroad.api.usecases.create.reputation;

/**
 * Сценарий создания репутации для текущего пользователя.
 * См. openspec/docs/ssot/reputation.md.
 */
public interface CreateReputationUseCase {

    /**
     * Создаёт начальную репутацию текущего пользователя.
     * Ошибки передаются в {@code Response}, см. openspec/docs/ssot/http-and-errors.md.
     */
    Response execute(Request request);

    /** Пустой запрос: пользователь берётся из контекста безопасности. */
    record Request() {
    }

    /** Результат создания репутации. */
    record Response(String userId, boolean success, String errorMessage) {
    }
}
