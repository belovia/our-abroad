package ru.belov.ourabroad.web.dto.comment;

/**
 * Тело {@code POST /api/comments}. См. openspec/docs/ssot/comments.md.
 */
public record CreateCommentBody(
        String entityId,
        String entityType,
        String content,
        String parentId
) {
}
