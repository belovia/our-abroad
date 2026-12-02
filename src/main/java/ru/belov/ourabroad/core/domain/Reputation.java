package ru.belov.ourabroad.core.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

/**
 * Доменная модель репутации пользователя: счёт и уровень.
 * См. openspec/docs/ssot/reputation.md.
 */
@Getter
@Setter
public class Reputation {

    private final String userId;
    private int score;
    private int level;

    private Reputation(String userId) {
        this.userId = userId;
    }

    /** Собирает репутацию из заданных значений; {@code userId} обязателен. */
    public static Reputation create(
            String userId,
            int score,
            int level
    ) {
        Objects.requireNonNull(userId, "userId must not be null");

        Reputation rep = new Reputation(userId);
        rep.score = score;
        rep.level = level;
        return rep;
    }

    /** Увеличивает счёт на положительную дельту и пересчитывает уровень. Норма: openspec/docs/ssot/reputation.md. */
    public void addPoints(int positiveDelta) {
        if (positiveDelta <= 0) {
            throw new IllegalArgumentException("positiveDelta must be > 0");
        }
        this.score += positiveDelta;
        this.level = levelForScore(this.score);
    }

    /** Вычисляет уровень по счёту. Норма: openspec/docs/ssot/reputation.md. */
    public static int levelForScore(int score) {
        if (score < 0) {
            return 1;
        }
        int computed = 1 + score / 100;
        return Math.min(10, Math.max(1, computed));
    }

    /** Изменяет счёт на произвольную дельту и пересчитывает уровень. Норма: openspec/docs/ssot/reputation.md. */
    public void applyScoreDelta(int delta) {
        this.score += delta;
        if (this.score < 0) {
            this.score = 0;
        }
        this.level = levelForScore(this.score);
    }
}