package ru.belov.ourabroad.poi.storage;

import ru.belov.ourabroad.core.domain.Question;

import java.util.List;
import java.util.Optional;

/**
 * Хранилище вопросов.
 * Используется {@code QuestionService}. См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/qa.md.
 */
public interface QuestionRepository {

    /** Сохраняет вопрос. */
    void save(Question question);

    /** Находит вопрос по идентификатору. */
    Optional<Question> findById(String id);

    /** Возвращает вопросы с учётом страницы и сортировки. */
    List<Question> findAll(org.springframework.data.domain.Pageable pageable, org.springframework.data.domain.Sort sort);

    /** Возвращает вопросы по тегу с учётом страницы и сортировки. */
    List<Question> findByTag(String tag, org.springframework.data.domain.Pageable pageable, org.springframework.data.domain.Sort sort);

    /** Прибавляет изменение к счётчику голосов; {@code false}, если строка не затронута. */
    boolean addVoteDelta(String questionId, int delta);

    /** Задаёт счётчик голосов; {@code false}, если строка не затронута. */
    boolean updateVotes(String questionId, int votes);

    /** Увеличивает счётчик ответов; {@code false}, если строка не затронута. */
    boolean incrementAnswersCount(String questionId);
}
