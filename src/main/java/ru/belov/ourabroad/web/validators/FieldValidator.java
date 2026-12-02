package ru.belov.ourabroad.web.validators;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import ru.belov.ourabroad.core.domain.Context;

import static ru.belov.ourabroad.web.validators.ErrorCode.FIELD_REQUIRED;
import static ru.belov.ourabroad.web.validators.ErrorCode.REQUEST_VALIDATION_ERROR;

/**
 * Общие проверки обязательных полей и самого запроса; ошибка фиксируется в {@code Context}.
 * См. openspec/docs/ssot/http-and-errors.md.
 */
@Component
public class FieldValidator {

    /** Проверяет, что строковое поле непустое; пропускает проверку, если контекст уже в ошибке. */
    public void validateRequiredField(String field, Context context) {
        if (!context.isSuccess()) {
            return;
        }
        if (!StringUtils.hasText(field)) {
            context.setError(FIELD_REQUIRED);
        }
    }

    /** Проверяет, что запрос передан (не {@code null}). */
    public void validateRequest(Object request, Context context) {
        if (request == null) {
            context.setError(REQUEST_VALIDATION_ERROR);
        }
    }

    /** Проверяет, что числовое поле задано; пропускает проверку, если контекст уже в ошибке. */
    public void validateRequiredField(Integer field, Context context) {
        if (!context.isSuccess()) {
            return;
        }
        if (field == null) {
            context.setError(FIELD_REQUIRED);
        }
    }
}
