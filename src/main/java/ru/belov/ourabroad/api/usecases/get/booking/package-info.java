/**
 * Сценарии чтения записей клиента и входящих записей специалиста.
 * Контроллер вызывает use case; use case берёт текущего пользователя через {@code CurrentUserProvider} и читает через {@code BookingService}.
 * См. openspec/docs/ssot/bookings.md и openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.api.usecases.get.booking;
