package ru.belov.ourabroad.api.usecases.get.verification;

import ru.belov.ourabroad.core.domain.Verification;

import java.util.List;

/**
 * Сценарий выборки верификаций текущего пользователя.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/verification.md
 */
public interface GetVerificationsByUserIdUseCase {

    /** Возвращает список верификаций текущего пользователя. */
    Response execute(Request request);

    /** Входные данные: пусто, пользователь берётся из контекста безопасности. */
    record Request() {
    }

    /** Исход: список верификаций, флаг успеха и сообщение. */
    record Response(List<Verification> verifications, boolean success, String errorMessage) {
    }
}
