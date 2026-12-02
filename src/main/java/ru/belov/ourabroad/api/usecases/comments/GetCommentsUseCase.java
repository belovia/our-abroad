package ru.belov.ourabroad.api.usecases.comments;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import ru.belov.ourabroad.api.usecases.services.comments.CommentThreadView;

import java.util.List;

/**
 * Use case получения комментариев сущности в виде веток.
 * См. openspec/docs/ssot/comments.md.
 */
public interface GetCommentsUseCase {

    /**
     * Возвращает ветки комментариев сущности; ошибки — через {@code Context}, см. openspec/docs/ssot/http-and-errors.md.
     */
    Response execute(Request request);

    /**
     * Вход: сущность, тип сущности, сортировка и страница.
     */
    record Request(
            String entityId,
            String entityType,
            Sort sort,
            Pageable pageable
    ) {
    }

    /**
     * Результат: ветки комментариев или сообщение об ошибке.
     */
    record Response(List<CommentThreadView> threads, boolean success, String errorMessage) {
    }
}
