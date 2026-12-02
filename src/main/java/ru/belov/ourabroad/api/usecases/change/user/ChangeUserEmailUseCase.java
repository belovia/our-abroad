package ru.belov.ourabroad.api.usecases.change.user;

/**
 * Сценарий смены email текущего пользователя.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md.
 */
public interface ChangeUserEmailUseCase {
    /** Валидирует новый email и сохраняет его. */
    Response execute(Request request);

    /** Входные данные: новый email. */
    record Request(String newEmail) {
    }

    /** Исход: идентификатор, флаг успеха и сообщение. */
    record Response(
            String userId,
            boolean success,
            String errorMessage
    ) {
    }
}
