package ru.belov.ourabroad.api.usecases.services.comments;

import ru.belov.ourabroad.core.domain.Comment;

import java.util.List;

/**
 * Ветка комментария.
 * См. openspec/docs/ssot/comments.md.
 */
public record CommentThreadView(Comment root, List<Comment> replies) {
}
