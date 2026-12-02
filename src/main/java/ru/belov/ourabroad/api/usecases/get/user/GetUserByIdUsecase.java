package ru.belov.ourabroad.api.usecases.get.user;

import ru.belov.ourabroad.core.domain.User;

/**
 * Сценарий чтения пользователя по идентификатору.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md.
 */
@FunctionalInterface
public interface GetUserByIdUsecase {

    /** Находит пользователя по идентификатору. */
    Response execute(Request request);

    /** Входные данные: идентификатор пользователя. */
    record Request(
            String userId) {
    }

    /** Исход чтения: пользователь, флаг успеха и сообщение. */
    record Response(
            User user,
            boolean success,
            String errorMessage
    ) {
    }
}
