package ru.belov.ourabroad.api.usecases.get.review;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Сценарий чтения отзывов профиля специалиста.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
public interface GetSpecialistReviewsUseCase {

    /** Возвращает отзывы профиля. */
    Response execute(Request request);

    /** Входные данные: идентификатор профиля. */
    record Request(String profileId) {
    }

    /** Элемент списка отзывов. */
    record ReviewItem(
            String id,
            String bookingId,
            String authorId,
            int score,
            String text,
            LocalDateTime createdAt
    ) {
    }

    /** Исход чтения: флаг успеха, сообщение и список отзывов. */
    record Response(
            boolean success,
            String message,
            List<ReviewItem> reviews
    ) {
    }
}
