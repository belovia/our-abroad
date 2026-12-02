package ru.belov.ourabroad.api.usecases.comments;

/**
 * Use case создания комментария текущего пользователя.
 * См. openspec/docs/ssot/comments.md.
 */
public interface CreateCommentUseCase {

    /**
     * Создаёт комментарий; ошибки — через {@code Context}, см. openspec/docs/ssot/http-and-errors.md.
     */
    Response execute(Request request);

    /**
     * Вход: сущность, тип сущности, текст и необязательный родитель.
     */
    record Request(
            String entityId,
            String entityType,
            String content,
            String parentId
    ) {
    }

    /**
     * Результат: id созданного комментария или сообщение об ошибке.
     */
    record Response(String commentId, boolean success, String errorMessage) {
    }
}
