package ru.belov.ourabroad.core.domain;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * Отзыв клиента о специалисте по записи.
 * См. openspec/docs/ssot/specialists.md.
 */
@Getter
@Builder
public class SpecialistReview {

    private final String id;
    private final String bookingId;
    private final String authorId;
    private final String specialistId;
    private final int score;
    private final String text;
    private final LocalDateTime createdAt;
}
