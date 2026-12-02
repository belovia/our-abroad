package ru.belov.ourabroad.api.usecases.services.qa;

import ru.belov.ourabroad.core.domain.Answer;
import ru.belov.ourabroad.core.domain.Context;

import java.util.List;

/**
 * Шаги над ответами для use case.
 * Работает через {@code AnswerRepository}; ошибки — через {@code Context}.
 * См. openspec/docs/ssot/qa.md
 */
public interface AnswerService {

    /** Сохраняет ответ; при указанном профиле специалиста проверяет его принадлежность автору. */
    void createAnswer(Answer answer, Context context);

    /** Возвращает ответы на вопрос. */
    List<Answer> findByQuestionId(String questionId, Context context);

    /** Возвращает ответы на вопрос в порядке показа, заданном SSOT. */
    List<Answer> getAnswersSorted(String questionId, Context context);

    /** Загружает ответ; при отсутствии пишет ошибку в {@code Context}. */
    Answer findById(String answerId, Context context);

    /** Загружает ответ для сценариев, где отсутствие записи — ошибка. */
    Answer findByIdOrError(String answerId, Context context);

    /** Применяет изменение счётчика голосов к ответу. */
    void applyVoteDelta(String answerId, int delta, Context context);

    /**
     * Принимает ответ от имени пользователя; правила принятия — в SSOT.
     * @return авторы и признак изменения для начисления репутации
     */
    AcceptAnswerResult acceptAnswer(String answerId, String userId, Context context);
}
