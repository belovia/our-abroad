package ru.belov.ourabroad.api.usecases.get.specialistservice;

import ru.belov.ourabroad.core.domain.SpecialistService;
/**
 * Сценарий чтения услуги специалиста по идентификатору услуги.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
@FunctionalInterface
public interface GetSpecialistServiceByServiceIdUseCase {

    /** Находит услугу по идентификатору. */
    Response execute(Request request);

    /** Входные данные: идентификатор услуги. */
    record Request(String serviceId) {}

    /** Исход чтения: услуга, флаг успеха и сообщение. */
    record Response(
            SpecialistService service,
            boolean success,
            String errorMessage
    ) {
    }
}
