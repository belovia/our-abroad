package ru.belov.ourabroad.api.usecases.qa;

import ru.belov.ourabroad.web.dto.qa.read.QuestionResponse;

import java.util.List;

/**
 * Сценарий получения списка вопросов.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/qa.md
 */
public interface GetQuestionsUseCase {

    /** Возвращает вопросы с учётом страницы, сортировки и тега. */
    Response execute(Request request);

    /** Режим сортировки списка вопросов. */
    enum SortMode {
        NEWEST,
        VOTES
    }

    /** Входные данные: страница, размер, режим сортировки и тег. */
    record Request(Integer page, Integer size, SortMode sort, String tag) {
    }

    /** Исход: список вопросов, флаг успеха и сообщение. */
    record Response(List<QuestionResponse> questions, boolean success, String errorMessage) {
    }
}

