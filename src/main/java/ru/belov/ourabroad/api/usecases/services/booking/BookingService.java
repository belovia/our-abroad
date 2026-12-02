package ru.belov.ourabroad.api.usecases.services.booking;

import ru.belov.ourabroad.core.domain.Booking;
import ru.belov.ourabroad.core.domain.Context;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Шаги над записями: создание, отмена, подтверждение, выборки и поиск.
 * Проверки прав и допустимости смены статуса — здесь; ошибки через {@code Context}, см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/bookings.md.
 */
public interface BookingService {

    /** Создаёт запись после проверки услуги специалиста; новая запись в начальном статусе. */
    Booking createBooking(
            String userId,
            String specialistId,
            String serviceId,
            LocalDateTime startTime,
            Context context
    );

    /** Отменяет запись от имени клиента. */
    void cancelBooking(String bookingId, String actingUserId, Context context);

    /** Подтверждает запись от имени пользователя-специалиста. */
    void confirmBooking(String bookingId, String actingSpecialistUserId, Context context);

    /** Записи клиента. */
    List<Booking> getUserBookings(String userId, Context context);

    /** Записи по идентификатору профиля специалиста. */
    List<Booking> getSpecialistBookings(String specialistProfileId, Context context);

    /** Находит запись по идентификатору. */
    Booking findById(String bookingId, Context context);
}
