package ru.belov.ourabroad.api.usecases.auth;

/**
 * Сценарии обновления access/refresh и выхода (отзыв refresh).
 * Ошибки — через сообщение в ответе; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md.
 */
public interface RefreshTokenUseCase {

    /** Ротирует refresh-токен и выдаёт новую пару токенов. */
    AuthenticationUseCase.AuthResponse refresh(RefreshRequest request);

    /** Отзывает переданный refresh-токен. */
    LogoutResponse logout(LogoutRequest request);

    /** Входные данные обновления токенов. */
    record RefreshRequest(String refreshToken) {
    }

    /** Входные данные выхода. */
    record LogoutRequest(String refreshToken) {
    }

    /** Исход выхода: флаг успеха и сообщение. */
    record LogoutResponse(boolean success, String message) {
    }
}
