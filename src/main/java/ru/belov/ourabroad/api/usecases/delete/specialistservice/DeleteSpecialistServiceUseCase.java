package ru.belov.ourabroad.api.usecases.delete.specialistservice;

/**
 * Сценарий удаления услуги специалиста.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
public interface DeleteSpecialistServiceUseCase {

    /** Удаляет услугу по идентификатору. */
    Response delete(String serviceId);

    /** Исход удаления: флаг успеха и сообщение. */
    record Response(boolean success, String message) {
    }
}
