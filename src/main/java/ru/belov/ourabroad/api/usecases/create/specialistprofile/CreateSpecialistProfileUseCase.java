package ru.belov.ourabroad.api.usecases.create.specialistprofile;

/**
 * Сценарий создания профиля специалиста для текущего пользователя.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
public interface CreateSpecialistProfileUseCase {

    /** Создаёт профиль текущего пользователя. */
    Response execute(Request request);

    /** Входные данные: описание профиля. */
    record Request(String description) {
    }

    /** Исход создания: пользователь, флаг успеха и сообщение. */
    record Response(
            String userId,
            boolean success,
            String errorMessage
    ) {
    }
}
