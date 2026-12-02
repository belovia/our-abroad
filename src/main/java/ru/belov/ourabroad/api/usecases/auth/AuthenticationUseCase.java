package ru.belov.ourabroad.api.usecases.auth;

/**
 * Сценарии регистрации и логина.
 * Ошибки — через сообщение в {@link AuthResponse}; коды см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md.
 */
public interface AuthenticationUseCase {

    /** Создаёт пользователя, профиль и выдаёт access/refresh. */
    AuthResponse register(RegisterRequest request);

    /** Проверяет учётные данные и выдаёт access/refresh. */
    AuthResponse login(LoginRequest request);

    /** Входные данные регистрации. */
    record RegisterRequest(
            String email,
            String phone,
            String password,
            String telegramUsername,
            String whatsAppNumber,
            String activity
    ) {
    }

    /** Входные данные логина. */
    record LoginRequest(String email, String password, String deviceInfo) {
    }

    /** Исход auth-сценария: флаги успеха и токены. */
    record AuthResponse(
            boolean success,
            String message,
            String userId,
            String accessToken,
            String refreshToken,
            long expiresInSeconds,
            String tokenType
    ) {
        public static AuthResponse error(String message) {
            return new AuthResponse(false, message, null, null, null, 0, null);
        }
    }
}
