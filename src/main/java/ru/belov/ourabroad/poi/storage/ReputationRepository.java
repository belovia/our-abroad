package ru.belov.ourabroad.poi.storage;

import ru.belov.ourabroad.core.domain.Reputation;

import java.util.Optional;

/**
 * Хранилище репутации пользователей.
 * См. openspec/docs/ssot/reputation.md.
 */
public interface ReputationRepository {

    /** Ищет репутацию по идентификатору пользователя. */
    Optional<Reputation> findByUserId(String userId);

    /** Сохраняет репутацию (вставка или обновление). */
    void save(Reputation reputation);

    /** Обновляет репутацию. */
    boolean update(Reputation reputation);
}