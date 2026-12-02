package ru.belov.ourabroad.core.domain;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

/**
 * Профиль специалиста: описание, признак активности, рейтинг, число отзывов и услуги.
 * См. openspec/docs/ssot/specialists.md.
 */
@Getter
@Setter
@Builder
public class SpecialistProfile {

    private final String id;
    private final String userId;

    private String description;
    private boolean active;
    private double rating;
    private int reviewsCount;
    private Set<SpecialistService> services;

    /** Включает профиль. */
    public void activate() {
        this.active = true;
    }

    /** Выключает профиль. */
    public void deactivate() {
        this.active = false;
    }

    /** Записывает пересчитанные рейтинг и число отзывов. */
    public void applyReviewStats(double rating, int reviewsCount) {
        this.rating = rating;
        this.reviewsCount = reviewsCount;
    }
}