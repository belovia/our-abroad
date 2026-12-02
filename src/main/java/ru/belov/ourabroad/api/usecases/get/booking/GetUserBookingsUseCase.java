package ru.belov.ourabroad.api.usecases.get.booking;

import ru.belov.ourabroad.core.enums.BookingStatus;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Сценарий чтения записей текущего клиента.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/bookings.md.
 */
public interface GetUserBookingsUseCase {

    /** Возвращает записи текущего клиента. */
    Response execute(Request request);

    /**
     * Пустой запрос намеренно: идентификатор пользователя берётся из JWT ({@code CurrentUserProvider}),
     * а не из параметров HTTP.
     */
    record Request() {
    }

    /** Элемент списка: данные одной записи. */
    record BookingItem(
            String id,
            String userId,
            String specialistId,
            String serviceId,
            LocalDateTime startTime,
            BookingStatus status,
            LocalDateTime createdAt
    ) {
    }

    /** Исход: флаг успеха, сообщение и список записей. */
    record Response(boolean success, String message, List<BookingItem> bookings) {
    }
}
