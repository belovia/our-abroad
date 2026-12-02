package ru.belov.ourabroad.api.usecases.change.specialistprofile;

import ru.belov.ourabroad.web.dto.change.SpecialistServiceDto;

import java.util.Set;
/**
 * Сценарий изменения профиля специалиста.
 * Ошибки — через {@code Context} и сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/specialists.md.
 */
@FunctionalInterface
public interface ChangeSpecialistProfileUseCase {

    /** Записывает новое описание профиля. */
    Response execute(Request request);

    /** Входные данные: профиль, описание, услуги. */
    record Request(
            String profileId,
            String description,
            Set<SpecialistServiceDto> services
    ) {
    }

    /** Исход изменения: профиль, флаг успеха и сообщение. */
    record Response(
            String profileId,
            boolean success,
            String message) {
    }
}
