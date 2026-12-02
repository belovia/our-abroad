package ru.belov.ourabroad.api.usecases.services.qa;

import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.core.enums.VoteType;

/**
 * Шаги голосования за вопрос и ответ.
 * Вызывается из {@code VoteUseCase}; хранение — через {@code VotePersistenceService}.
 * См. openspec/docs/ssot/qa.md
 */
public interface VoteService {

    /** Применяет голос к вопросу. */
    VoteApplyResult voteQuestion(String voterUserId, String questionId, VoteType voteType, Context context);

    /** Применяет голос к ответу. */
    VoteApplyResult voteAnswer(String voterUserId, String answerId, VoteType voteType, Context context);
}
