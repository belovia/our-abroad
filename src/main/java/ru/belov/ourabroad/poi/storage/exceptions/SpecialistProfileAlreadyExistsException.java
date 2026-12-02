package ru.belov.ourabroad.poi.storage.exceptions;

/** Исключение хранилища: профиль специалиста уже существует. См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/http-and-errors.md. */
public class SpecialistProfileAlreadyExistsException extends RuntimeException {
    public SpecialistProfileAlreadyExistsException(String specialistProfileId) {
        super("User with specialistProfileId " + specialistProfileId + " already exists");
    }
}
