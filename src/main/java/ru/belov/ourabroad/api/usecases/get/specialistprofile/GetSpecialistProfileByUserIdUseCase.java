package ru.belov.ourabroad.api.usecases.get.specialistprofile;

import ru.belov.ourabroad.core.domain.SpecialistProfile;

/**
 * Сценарий чтения профиля специалиста по идентификатору пользователя.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
@FunctionalInterface
public interface GetSpecialistProfileByUserIdUseCase {
    /** Находит профиль пользователя и подгружает его услуги. */
    Response execute(Request request);

    /** Входные данные: идентификатор пользователя. */
    record Request(String userId) {
    }

    /** Исход чтения: профиль, флаг успеха и сообщение. */
    record Response(SpecialistProfile specialist, boolean success,
                    String errorMessage) {
    }
}
