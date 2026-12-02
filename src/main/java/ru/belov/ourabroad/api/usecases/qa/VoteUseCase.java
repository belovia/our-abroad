package ru.belov.ourabroad.api.usecases.qa;

import ru.belov.ourabroad.core.enums.QaVoteTarget;
import ru.belov.ourabroad.core.enums.VoteType;

/**
 * Сценарий голосования за вопрос или ответ.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/qa.md; репутация автора — openspec/docs/ssot/reputation.md.
 */
public interface VoteUseCase {

    /** Применяет голос текущего пользователя к вопросу или ответу. */
    Response execute(Request request);

    /** Входные данные: цель голоса, идентификатор сущности и тип голоса. */
    record Request(
            QaVoteTarget target,
            String entityId,
            VoteType voteType
    ) {
    }

    /** Исход: флаг успеха и сообщение. */
    record Response(boolean success, String errorMessage) {
    }
}
