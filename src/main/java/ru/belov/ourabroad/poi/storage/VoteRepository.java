package ru.belov.ourabroad.poi.storage;

import ru.belov.ourabroad.core.domain.Vote;

import java.util.Optional;

/**
 * Хранилище голосов Q&amp;A.
 * Используется {@code VotePersistenceService}. См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/qa.md.
 */
public interface VoteRepository {

    /** Находит голос пользователя за сущность. */
    Optional<Vote> findByUserIdAndEntityId(String userId, String entityId);

    /** Сохраняет голос; {@code false}, если строка не затронута. */
    boolean save(Vote vote);

    /** Обновляет тип голоса; {@code false}, если строка не затронута. */
    boolean updateType(Vote vote);

    /** Удаляет голос по идентификатору. */
    void deleteById(String voteId);
}
