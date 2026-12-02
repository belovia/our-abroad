package ru.belov.ourabroad.api.usecases.update;

import ru.belov.ourabroad.web.dto.update.UpdateUserRequest;

/**
 * Сценарий частичного обновления учётных данных текущего пользователя.
 * Ошибки фиксируются в {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md.
 */
public interface UserUpdateUsecase {

    /** Валидирует переданные поля и сохраняет только заданные. */
    void updateUser(UpdateUserRequest request);
}
