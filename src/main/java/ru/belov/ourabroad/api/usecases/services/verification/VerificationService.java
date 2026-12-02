package ru.belov.ourabroad.api.usecases.services.verification;

import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.core.domain.Verification;
import ru.belov.ourabroad.core.enums.VerificationType;

import java.util.List;

/**
 * Шаги над верификациями: чтение, сохранение, смена статуса, проверка дубликата.
 * Вызывается use case, хранение — через {@code VerificationRepository}.
 * См. openspec/docs/ssot/verification.md
 */
public interface VerificationService {

    /**
     * Находит верификацию по идентификатору; при отсутствии фиксирует ошибку в {@code context}.
     * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
     */
    Verification findById(String id, Context context);

    /** Возвращает верификации пользователя. */
    List<Verification> findByUserId(String userId, Context context);

    /** Сохраняет верификацию. */
    void save(Verification verification, Context context);

    /** Сохраняет изменённый статус верификации. */
    void updateStatus(Verification verification, Context context);

    /** Проверяет, есть ли уже подходящая незавершённая верификация для пользователя, типа и связанной сущности. */
    boolean hasPendingDuplicate(String userId, VerificationType type, String relatedEntityId);
}
