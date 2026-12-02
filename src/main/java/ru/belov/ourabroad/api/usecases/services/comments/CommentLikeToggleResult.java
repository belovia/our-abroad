package ru.belov.ourabroad.api.usecases.services.comments;

/**
 * Итог переключения лайка комментария.
 *
 * @param likedAfter {@code true}, если после операции лайк у пользователя есть (поставили), иначе сняли.
 */
public record CommentLikeToggleResult(boolean likedAfter) {
}
