package ru.belov.ourabroad.api.usecases.create.specialistservice;

/**
 * Сценарий создания услуги специалиста.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
public interface CreateSpecialistServiceUseCase {
    /** Создаёт услугу профиля. */
    Response execute(Request request);

    /** Входные данные: профиль, название, описание, цена, валюта. */
    public record Request(
            String specialistProfileId,
            String title,
            String description,
            Integer price,
            String currency) {
    }

    /** Исход создания: профиль, флаг успеха и сообщение. */
    public record Response(
            String specialistProfileId,
            boolean success,
            String message
    ) {
    }
}