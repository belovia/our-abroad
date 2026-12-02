package ru.belov.ourabroad.poi.storage.exceptions;

/**
 * Исключение хранилища: ошибка валидации данных.
 * См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/http-and-errors.md.
 */
public class ValidationException extends RuntimeException {

    public ValidationException(String message) {
        super(message);
    }
}