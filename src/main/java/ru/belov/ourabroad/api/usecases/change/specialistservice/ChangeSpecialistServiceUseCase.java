package ru.belov.ourabroad.api.usecases.change.specialistservice;

/**
 * Сценарий изменения услуги специалиста.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
public interface ChangeSpecialistServiceUseCase {
    /** Применяет изменения полей к существующей услуге. */
    Response execute(Request request);

    /** Входные данные: услуга и новые значения полей. */
    public record Request(
            String serviceId,
            String title,
            Integer price,
            String description
    ) {}

    /** Исход изменения: услуга, флаг успеха и сообщение. */
    public record Response(
            String serviceId,
            boolean success,
            String message
    ) {}


}
