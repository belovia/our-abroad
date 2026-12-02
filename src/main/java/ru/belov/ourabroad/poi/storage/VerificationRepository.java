package ru.belov.ourabroad.poi.storage;

import ru.belov.ourabroad.core.domain.Verification;
import ru.belov.ourabroad.core.enums.VerificationType;

import java.util.List;
import java.util.Optional;

/**
 * Хранилище верификаций.
 * Используется {@code VerificationService}. См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/verification.md.
 */
public interface VerificationRepository {

    /** Находит верификацию по идентификатору. */
    Optional<Verification> findById(String id);

    /** Возвращает верификации пользователя. */
    List<Verification> findByUserId(String userId);

    /** Ищет незавершённую верификацию по пользователю, типу и связанной сущности. */
    Optional<Verification> findPendingByUserTypeAndRelated(
            String userId,
            VerificationType type,
            String relatedEntityId
    );

    /** Сохраняет верификацию (вставка или обновление по id). */
    void save(Verification verification);

    /** Обновляет статус и время; {@code true}, если строка найдена. */
    boolean updateStatus(Verification verification);
}
