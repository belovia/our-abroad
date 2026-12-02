package ru.belov.ourabroad.api.usecases.services.qa;

import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.core.domain.Vote;

/**
 * Инкапсулирует работу с хранилищем голосов (таблица qa_votes).
 * См. openspec/docs/ssot/qa.md
 */
public interface VotePersistenceService {

    /**
     * @return существующий голос или {@code null}, если записи нет (это не ошибка)
     */
    Vote findVote(String userId, String entityId, Context context);

    /** Сохраняет новый голос. */
    void createVote(Vote vote, Context context);

    /** Обновляет тип существующего голоса. */
    void updateVote(Vote vote, Context context);

    /** Применяет изменение счётчика голосов к вопросу. */
    void applyVoteDeltaToQuestion(String questionId, int delta, Context context);

    /** Применяет изменение счётчика голосов к ответу. */
    void applyVoteDeltaToAnswer(String answerId, int delta, Context context);
}
