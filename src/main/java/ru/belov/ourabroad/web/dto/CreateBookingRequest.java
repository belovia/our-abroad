package ru.belov.ourabroad.web.dto;

import java.time.LocalDateTime;

/** Тело запроса создания записи. См. openspec/docs/ssot/bookings.md. */
public record CreateBookingRequest(
        String specialistId,
        String serviceId,
        LocalDateTime startTime
) {
}
