package ru.belov.ourabroad.api.usecases.change.user;

/**
 * Сценарий блокировки пользователя (административный).
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md.
 */
public interface BlockUserUseCase {
    /** Переводит пользователя в заблокированный статус. */
    Response execute(Request request);

    /** Входные данные: идентификатор пользователя. */
    record Request(String userId) {
    }

    /** Исход: идентификатор, флаг успеха и сообщение. */
    record Response(
            String userId,
            boolean success,
            String message
    ) {
    }
}
