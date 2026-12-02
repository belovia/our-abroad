package ru.belov.ourabroad.api.usecases.get.user;

import ru.belov.ourabroad.core.domain.User;

/**
 * Сценарий чтения пользователя по телефону.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md.
 */
@FunctionalInterface
public interface GetUserByPhoneUseCase {

    /** Находит пользователя по телефону для текущего пользователя. */
    Response execute(Request request);

    /** Входные данные: телефон. */
    record Request(String phone) {
    }

    /** Исход чтения: пользователь, флаг успеха и сообщение. */
    record Response(
            User user,
            boolean success,
            String errorMessage
    ) {
    }
}
