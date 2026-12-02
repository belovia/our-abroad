package ru.belov.ourabroad.api.usecases.comments;

/**
 * Use case переключения лайка комментария текущим пользователем.
 * См. openspec/docs/ssot/comments.md.
 */
public interface LikeCommentUseCase {

    /**
     * Ставит или снимает лайк; ошибки — через {@code Context}, см. openspec/docs/ssot/http-and-errors.md.
     */
    Response execute(Request request);

    /**
     * Вход: id комментария.
     */
    record Request(String commentId) {
    }

    /**
     * @param liked {@code true}, если после запроса лайк активен
     */
    record Response(boolean liked, boolean success, String errorMessage) {
    }
}
