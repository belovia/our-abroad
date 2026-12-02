package ru.belov.ourabroad.api.usecases.qa;

/**
 * Сценарий принятия ответа автором вопроса.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/qa.md.
 */
public interface AcceptAnswerUseCase {

    /** Принимает ответ на вопрос текущего пользователя. */
    Response execute(Request request);

    /** Входные данные: идентификатор ответа. */
    record Request(String answerId) {
    }

    /** Исход: флаг успеха и сообщение. */
    record Response(boolean success, String message) {
    }
}
