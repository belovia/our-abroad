package ru.belov.ourabroad.api.usecases.create.booking;

import ru.belov.ourabroad.core.enums.BookingStatus;

import java.time.LocalDateTime;

/**
 * Сценарий создания записи клиентом.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/bookings.md.
 */
public interface CreateBookingUseCase {

    /** Создаёт запись для текущего пользователя к указанному специалисту и услуге. */
    Response execute(Request request);

    /** Входные данные: специалист, услуга, время начала. */
    record Request(
            String specialistId,
            String serviceId,
            LocalDateTime startTime
    ) {
    }

    /** Исход: флаг успеха, сообщение и данные созданной записи. */
    record Response(
            boolean success,
            String message,
            String bookingId,
            String userId,
            String specialistId,
            String serviceId,
            LocalDateTime startTime,
            BookingStatus status,
            LocalDateTime createdAt
    ) {
    }
}
