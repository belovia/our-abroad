package ru.belov.ourabroad.api.usecases.services.auth;

/** Результат ротации refresh-токена: владелец и новый сырой токен. */
public record RefreshRotationResult(String userId, String newRawRefreshToken) {
}
