package ru.belov.ourabroad.api.usecases.get.specialistprofile;

import ru.belov.ourabroad.core.domain.SpecialistProfile;
/**
 * Сценарий чтения профиля специалиста по идентификатору профиля.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
@FunctionalInterface
public interface GetSpecialistProfileByIdUseCase {
    /** Находит профиль и подгружает его услуги. */
    Response execute(Request request);

    /** Входные данные: идентификатор профиля. */
    record Request(String specialistProfileId) {
    }

    /** Исход чтения: профиль, флаг успеха и сообщение. */
    record Response(SpecialistProfile specialist, boolean success,
                    String errorMessage) {
    }
}
