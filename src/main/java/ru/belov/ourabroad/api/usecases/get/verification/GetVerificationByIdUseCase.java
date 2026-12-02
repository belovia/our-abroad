package ru.belov.ourabroad.api.usecases.get.verification;

import ru.belov.ourabroad.core.domain.Verification;

/**
 * Сценарий чтения верификации по идентификатору.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/verification.md
 */
public interface GetVerificationByIdUseCase {

    /** Находит верификацию по {@code verificationId}. */
    Response execute(Request request);

    /** Входные данные: идентификатор верификации. */
    record Request(String verificationId) {
    }

    /** Исход: верификация, флаг успеха и сообщение. */
    record Response(Verification verification, boolean success, String errorMessage) {
    }
}
