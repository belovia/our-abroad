package ru.belov.ourabroad.poi.storage.exceptions;

/** Исключение хранилища: профиль специалиста не найден. См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/http-and-errors.md. */
public class SpecialistProfileNotFoundException extends RuntimeException {

    public SpecialistProfileNotFoundException(String profileId) {
        super("SpecialistProfile with profileId " + profileId + " not found");
    }
}
