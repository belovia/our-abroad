package ru.belov.ourabroad.api.usecases.create.verification;

import ru.belov.ourabroad.core.enums.VerificationType;

/**
 * Сценарий создания верификации текущего пользователя.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/verification.md
 */
public interface CreateVerificationUseCase {

    /** Создаёт верификацию заданного типа для текущего пользователя. */
    Response execute(Request request);

    /** Входные данные: тип и связанная сущность. */
    record Request(VerificationType type, String relatedEntityId) {
    }

    /** Исход: идентификатор созданной верификации, флаг успеха и сообщение. */
    record Response(String verificationId, boolean success, String errorMessage) {
    }
}
