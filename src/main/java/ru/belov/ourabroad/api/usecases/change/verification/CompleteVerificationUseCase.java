package ru.belov.ourabroad.api.usecases.change.verification;

/**
 * Сценарий завершения верификации.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/verification.md
 */
public interface CompleteVerificationUseCase {

    /** Переводит верификацию в завершённое состояние через {@code Verification}. */
    Response execute(Request request);

    /** Входные данные: идентификатор верификации. */
    record Request(String verificationId) {
    }

    /** Исход: идентификатор, флаг успеха и сообщение. */
    record Response(String verificationId, boolean success, String errorMessage) {
    }
}
