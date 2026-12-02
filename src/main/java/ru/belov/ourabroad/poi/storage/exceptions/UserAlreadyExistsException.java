package ru.belov.ourabroad.poi.storage.exceptions;

/**
 * Исключение хранилища: пользователь с таким email уже существует.
 * См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/http-and-errors.md.
 */
public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String email) {
        super("User with email " + email + " already exists");
    }
}
