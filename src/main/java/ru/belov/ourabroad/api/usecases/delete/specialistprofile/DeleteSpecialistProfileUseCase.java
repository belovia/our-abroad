package ru.belov.ourabroad.api.usecases.delete.specialistprofile;

/**
 * Сценарий удаления профиля специалиста.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
public interface DeleteSpecialistProfileUseCase {

    /** Удаляет профиль специалиста. */
    Response delete(String specialistProfileId);

    /** Исход удаления: флаг успеха и сообщение. */
    record Response(boolean success, String message) {
    }
}
