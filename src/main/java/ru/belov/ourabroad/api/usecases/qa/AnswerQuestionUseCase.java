package ru.belov.ourabroad.api.usecases.qa;

/**
 * Сценарий ответа на вопрос от текущего пользователя.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/qa.md
 */
public interface AnswerQuestionUseCase {

    /** Создаёт ответ на вопрос и возвращает его идентификатор. */
    Response execute(Request request);

    /** Входные данные: вопрос, текст и необязательный профиль специалиста. */
    record Request(String questionId, String content, String specialistProfileId) {
    }

    /** Исход: идентификаторы ответа и вопроса, флаг успеха и сообщение. */
    record Response(String answerId, String questionId, boolean success, String errorMessage) {
    }
}
