package ru.belov.ourabroad.core.domain;

import lombok.Getter;
import ru.belov.ourabroad.web.validators.ErrorCode;

/**
 * Исход сценария: флаг успеха и код ошибки; первая ошибка фиксируется и не перезаписывается.
 * Коды и сообщения — в openspec/docs/ssot/http-and-errors.md; слой — в openspec/docs/ssot/layers.md.
 */
@Getter
public class Context {

    private boolean success;
    private ErrorCode errorCode;

    public Context() {
        this.success = true;
    }

    /** Помечает сценарий успешным и ставит код успеха для сообщения в ответе. */
    public void setSuccessResult() {
        this.success = true;
        this.errorCode = ErrorCode.SUCCESS;
    }

    /** Фиксирует первую ошибку; повторный вызов её не меняет. */
    public void setError(ErrorCode errorCode) {
        if (!success) {
            return;
        }
        this.success = false;
        this.errorCode = errorCode;
    }

    /** Сообщение ошибки или {@code null}, если кода нет. */
    public String getErrorMessage() {
        return errorCode != null ? errorCode.getMessage() : null;
    }
}
