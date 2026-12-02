package ru.belov.ourabroad.poi.storage;

import ru.belov.ourabroad.core.domain.SpecialistReview;

import java.util.List;

/**
 * Хранение {@link ru.belov.ourabroad.core.domain.SpecialistReview}: сохранение, поиск, агрегаты оценок.
 * См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/specialists.md.
 */
public interface SpecialistReviewRepository {

    /** Сохраняет отзыв. */
    void save(SpecialistReview review);

    /** Проверяет, есть ли отзыв по записи. */
    boolean existsByBookingId(String bookingId);

    /** Возвращает отзывы профиля, новые первыми. */
    List<SpecialistReview> findBySpecialistId(String specialistId);

    /** Считает средний балл и число отзывов профиля. */
    ReviewStats averageScoreAndCount(String specialistId);

    /** Агрегат оценок профиля: рейтинг и число отзывов. */
    record ReviewStats(double rating, int reviewsCount) {
    }
}
