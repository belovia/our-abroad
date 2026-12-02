package ru.belov.ourabroad.api.usecases.services.qa;

/**
 * Результат принятия ответа: авторы ответа и вопроса и признак изменения.
 * См. openspec/docs/ssot/qa.md
 */
public record AcceptAnswerResult(
        String answerAuthorId,
        String questionAuthorId,
        boolean changed
) {
}

