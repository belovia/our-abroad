package ru.belov.ourabroad.api.usecases.change.user;

/**
 * Сценарий смены телефона текущего пользователя.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md.
 */
public interface ChangeUserPhoneUseCase {
    /** Валидирует новый телефон, проверяет уникальность и сохраняет его. */
    Response execute(Request request);

    /** Входные данные: новый телефон. */
    record Request(String newPhone) {
    }

    /** Исход: идентификатор, флаг успеха и сообщение. */
    record Response(
            String userId,
            boolean success,
            String message
    ) {
    }
}
