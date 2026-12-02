package ru.belov.ourabroad.api.usecases.qa;

import ru.belov.ourabroad.web.dto.qa.read.AnswerResponse;

import java.util.List;

/**
 * Сценарий получения ответов на вопрос.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/qa.md
 */
public interface GetAnswersByQuestionUseCase {

    /** Возвращает ответы на вопрос в порядке, заданном SSOT. */
    Response execute(Request request);

    /** Входные данные: идентификатор вопроса. */
    record Request(String questionId) {
    }

    /** Исход: список ответов, флаг успеха и сообщение. */
    record Response(List<AnswerResponse> answers, boolean success, String errorMessage) {
    }
}

