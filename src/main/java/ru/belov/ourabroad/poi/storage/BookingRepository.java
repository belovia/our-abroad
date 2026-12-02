package ru.belov.ourabroad.poi.storage;

import ru.belov.ourabroad.core.domain.Booking;
import ru.belov.ourabroad.core.enums.BookingStatus;

import java.util.List;
import java.util.Optional;

/**
 * Хранилище записей к специалисту.
 * См. openspec/docs/ssot/bookings.md и openspec/docs/ssot/persistence.md.
 */
public interface BookingRepository {

    /** Сохраняет запись (upsert по {@code id}). */
    void save(Booking booking);

    Optional<Booking> findById(String id);

    List<Booking> findByUserId(String userId);

    List<Booking> findBySpecialistId(String specialistId);

    /** Меняет статус; {@code true}, если запись найдена. */
    boolean updateStatus(String bookingId, BookingStatus status);
}
