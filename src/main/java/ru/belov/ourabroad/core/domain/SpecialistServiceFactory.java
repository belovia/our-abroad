package ru.belov.ourabroad.core.domain;

import java.util.Objects;
import java.util.UUID;

/**
 * Фабрика {@link SpecialistService}: новая услуга и восстановление из БД.
 * См. openspec/docs/ssot/specialists.md.
 */
public class SpecialistServiceFactory {

    private SpecialistServiceFactory() {}

    /** Восстанавливает услугу из строки БД. */
    public static SpecialistService fromDb(
            String id,
            String specialistId,
            String title,
            String description,
            Integer price,
            String currency,
            boolean active
    ) {
        return new SpecialistService(
                id,
                specialistId,
                title,
                description,
                price,
                currency,
                active
        );
    }

    /** Создаёт новую активную услугу с идентификатором. */
    public static SpecialistService create(
            String specialistId,
            String title,
            String description,
            Integer price,
            String currency
    ) {
        Objects.requireNonNull(specialistId, "specialistId must not be null");
        Objects.requireNonNull(title, "title must not be null");
        Objects.requireNonNull(price, "price must not be null");
        Objects.requireNonNull(currency, "currency must not be null");

        String id = UUID.randomUUID().toString();

        return new SpecialistService(
                id,
                specialistId,
                title,
                description,
                price,
                currency,
                true
        );
    }
}
