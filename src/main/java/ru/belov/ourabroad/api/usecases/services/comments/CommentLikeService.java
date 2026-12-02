package ru.belov.ourabroad.api.usecases.services.comments;

import ru.belov.ourabroad.core.domain.Context;

/**
 * Шаг переключения лайка комментария; вызывается use case.
 * См. openspec/docs/ssot/comments.md.
 */
public interface CommentLikeService {

    /**
     * Переключает лайк комментария; ошибки — через {@code Context}, см. openspec/docs/ssot/http-and-errors.md.
     * См. openspec/docs/ssot/comments.md.
     *
     * @return результат или {@code null} при ошибке
     */
    CommentLikeToggleResult likeComment(String userId, String commentId, Context context);
}
