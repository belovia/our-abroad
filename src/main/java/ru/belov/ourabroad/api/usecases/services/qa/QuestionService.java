package ru.belov.ourabroad.api.usecases.services.qa;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.core.domain.Question;

import java.util.List;

/**
 * Шаги над вопросами для use case.
 * Работает через {@code QuestionRepository}; ошибки — через {@code Context}.
 * См. openspec/docs/ssot/qa.md
 */
public interface QuestionService {

    /** Сохраняет вопрос. */
    void createQuestion(Question question, Context context);

    /** Загружает вопрос; при отсутствии пишет ошибку в {@code Context}. */
    Question findById(String questionId, Context context);

    /**
     * Загрузка вопроса для сценариев, где отсутствие записи — ошибка (аналог {@link #findById}).
     */
    Question findByIdOrError(String questionId, Context context);

    /** Увеличивает счётчик ответов вопроса. */
    void incrementAnswersCount(String questionId, Context context);

    /** Применяет изменение счётчика голосов к вопросу. */
    void applyVoteDelta(String questionId, int delta, Context context);

    /** Возвращает вопросы с учётом страницы и сортировки. */
    List<Question> findQuestionsPage(Pageable pageable, Sort sort);

    /** Возвращает вопросы по тегу с учётом страницы и сортировки. */
    List<Question> findQuestionsByTag(String tag, Pageable pageable, Sort sort);
}
