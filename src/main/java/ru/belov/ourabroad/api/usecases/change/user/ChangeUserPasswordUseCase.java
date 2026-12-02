package ru.belov.ourabroad.api.usecases.change.user;

/**
 * Сценарий смены пароля текущего пользователя.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md.
 */
public interface ChangeUserPasswordUseCase {
    /** Сверяет старый пароль, проверяет новый и сохраняет его хеш. */
    Response execute(Request request);

    /** Входные данные: старый и новый пароли. */
    record Request(String oldPassword, String newPassword) {
    }

    /** Исход: идентификатор, флаг успеха и сообщение. */
    record Response(
            String userId,
            boolean success,
            String errorMessage
    ) {
    }
}
