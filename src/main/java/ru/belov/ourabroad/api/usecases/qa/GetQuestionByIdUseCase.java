package ru.belov.ourabroad.api.usecases.qa;

import ru.belov.ourabroad.web.dto.qa.read.QuestionResponse;

/**
 * Сценарий получения вопроса по идентификатору.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/qa.md
 */
public interface GetQuestionByIdUseCase {

    /** Возвращает вопрос по идентификатору. */
    Response execute(Request request);

    /** Входные данные: идентификатор вопроса. */
    record Request(String questionId) {
    }

    /** Исход: вопрос, флаг успеха и сообщение. */
    record Response(QuestionResponse question, boolean success, String errorMessage) {
    }
}

