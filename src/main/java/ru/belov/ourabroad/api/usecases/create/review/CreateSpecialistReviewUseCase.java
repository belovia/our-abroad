package ru.belov.ourabroad.api.usecases.create.review;

/**
 * Сценарий создания отзыва о специалисте по записи текущего клиента.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
public interface CreateSpecialistReviewUseCase {

    /** Сохраняет отзыв и пересчитывает рейтинг профиля. */
    Response execute(Request request);

    /** Входные данные: запись, оценка, текст. */
    record Request(String bookingId, int score, String text) {
    }

    /** Исход создания: отзыв, флаг успеха и сообщение. */
    record Response(
            String reviewId,
            boolean success,
            String message
    ) {
    }
}
