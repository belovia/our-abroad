package ru.belov.ourabroad.api.usecases.qa;

/**
 * Константы очков репутации за действия в Q&amp;A.
 * Значения и условия начисления — в openspec/docs/ssot/qa.md и openspec/docs/ssot/reputation.md.
 */
public final class QaReputationRules {

    /** Очки за новый вопрос. */
    public static final int POINTS_NEW_QUESTION = 5;
    /** Очки за новый ответ. */
    public static final int POINTS_NEW_ANSWER = 10;
    /** Очки автору принятого ответа. */
    public static final int POINTS_ACCEPTED_ANSWER_AUTHOR = 50;
    /** Очки автору вопроса за принятие ответа. */
    public static final int POINTS_ACCEPTED_ANSWER_QUESTION_AUTHOR = 2;

    private QaReputationRules() {}
}
