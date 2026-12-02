package ru.belov.ourabroad.api.usecases.change.booking;

/**
 * Сценарий подтверждения записи специалистом.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/bookings.md.
 */
public interface ConfirmBookingUseCase {

    /** Специалист подтверждает запись по идентификатору. */
    Response execute(Request request);

    /** Входные данные: идентификатор записи. */
    record Request(String bookingId) {
    }

    /** Исход: флаг успеха и сообщение. */
    record Response(boolean success, String message) {
    }
}
