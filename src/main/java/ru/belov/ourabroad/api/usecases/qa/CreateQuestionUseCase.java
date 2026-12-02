package ru.belov.ourabroad.api.usecases.qa;

import java.util.Set;

/**
 * Сценарий создания вопроса от текущего пользователя.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/qa.md
 */
public interface CreateQuestionUseCase {

    /** Создаёт вопрос и возвращает его идентификатор. */
    Response execute(Request request);

    /** Входные данные: заголовок, текст и теги. */
    record Request(String title, String content, Set<String> tags) {
    }

    /** Исход: идентификатор вопроса, флаг успеха и сообщение. */
    record Response(String questionId, boolean success, String errorMessage) {
    }
}
