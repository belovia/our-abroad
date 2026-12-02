package ru.belov.ourabroad.api.usecases.create.user;

/**
 * Сценарий создания пользователя вместе с пустым профилем.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md.
 */
public interface CreateUserUseCase {

    /** Валидирует запрос, проверяет уникальность и сохраняет пользователя. */
    Response execute(Request request);

    /** Входные данные создания пользователя. */
    record Request(
            String email,
            String phone,
            String password,
            String telegramUsername,
            String whatsAppNumber,
            String activity
    ) {
    }

    /** Исход создания: идентификатор, флаг успеха и сообщение. */
    record Response(
            String userId,
            boolean success,
            String errorMessage
    ) {}
}
