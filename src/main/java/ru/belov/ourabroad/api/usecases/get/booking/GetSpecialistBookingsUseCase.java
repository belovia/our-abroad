package ru.belov.ourabroad.api.usecases.get.booking;

import ru.belov.ourabroad.core.enums.BookingStatus;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Сценарий чтения входящих записей специалиста.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/bookings.md.
 */
public interface GetSpecialistBookingsUseCase {

    /** Возвращает записи профиля специалиста текущего пользователя. */
    Response execute(Request request);

    /** Пустой запрос: специалист определяется по JWT ({@code CurrentUserProvider}). */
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
