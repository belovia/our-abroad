package ru.belov.ourabroad.api.usecases;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ru.belov.ourabroad.api.usecases.services.user.UserService;
import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.core.domain.User;

/**
 * Базовый класс сценариев над пользователем: общий доступ к {@link UserService}.
 * См. openspec/docs/ssot/layers.md.
 */
@RequiredArgsConstructor
@Slf4j
public class AbstractUserUseCase {

    protected final UserService userService;

    /** Загружает пользователя, если контекст ещё без ошибки; иначе {@code null}. */
    protected User findExistsUser(String userId, Context context) {
        if (!context.isSuccess()) {
            return null;
        }
        return userService.findById(userId, context);
    }
}
