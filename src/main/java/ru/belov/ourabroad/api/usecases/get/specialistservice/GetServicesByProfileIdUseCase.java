package ru.belov.ourabroad.api.usecases.get.specialistservice;

import ru.belov.ourabroad.core.domain.SpecialistService;

import java.util.Set;

/**
 * Сценарий чтения услуг профиля специалиста.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
@FunctionalInterface
public interface GetServicesByProfileIdUseCase {

    /** Возвращает услуги профиля. */
    Response execute(Request request);

    /** Входные данные: идентификатор профиля. */
    record Request(String specialistProfileId) {}

    /** Исход чтения: услуги, флаг успеха и сообщение. */
    record Response(
            Set<SpecialistService> services,
            boolean success,
            String errorMessage
    ) {}

}
