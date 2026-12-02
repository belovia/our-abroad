package ru.belov.ourabroad.poi.storage;

import ru.belov.ourabroad.core.domain.Answer;

import java.util.List;
import java.util.Optional;

/**
 * Хранилище ответов.
 * Используется {@code AnswerService}. См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/qa.md.
 */
public interface AnswerRepository {

    /** Сохраняет ответ. */
    void save(Answer answer);

    /** Находит ответ по идентификатору. */
    Optional<Answer> findById(String id);

    /** Возвращает ответы на вопрос. */
    List<Answer> findByQuestionId(String questionId);

    /** Возвращает ответы на вопрос в порядке показа; страница необязательна. */
    List<Answer> findByQuestionIdSorted(String questionId, org.springframework.data.domain.Pageable pageable);

    /** Находит принятый ответ на вопрос. */
    Optional<Answer> findAcceptedByQuestionId(String questionId);

    /** Снимает признак принятия с ответов вопроса. */
    void clearAcceptedByQuestionId(String questionId);

    /** Задаёт признак принятия ответа. */
    void setAccepted(String answerId, boolean accepted);

    /** Прибавляет изменение к счётчику голосов; {@code false}, если строка не затронута. */
    boolean addVoteDelta(String answerId, int delta);
}
