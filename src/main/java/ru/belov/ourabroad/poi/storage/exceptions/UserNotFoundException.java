package ru.belov.ourabroad.poi.storage.exceptions;

/**
 * Исключение хранилища: пользователь не найден.
 * См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/http-and-errors.md.
 */
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String userId) {
        super("User not found: " + userId);
    }
}
