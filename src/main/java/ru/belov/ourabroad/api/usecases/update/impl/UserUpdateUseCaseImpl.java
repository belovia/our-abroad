package ru.belov.ourabroad.api.usecases.update.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import ru.belov.ourabroad.api.usecases.AbstractUserUseCase;
import ru.belov.ourabroad.api.usecases.services.user.UserService;
import ru.belov.ourabroad.api.usecases.update.UserUpdateUsecase;
import ru.belov.ourabroad.config.security.CurrentUserProvider;
import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.core.domain.User;
import ru.belov.ourabroad.web.dto.update.UpdateUserRequest;
import ru.belov.ourabroad.web.validators.ErrorCode;
import ru.belov.ourabroad.web.validators.UserValidator;

/** Реализация {@link UserUpdateUsecase}. */
@Service
@Slf4j
@Transactional
public class UserUpdateUseCaseImpl extends AbstractUserUseCase implements UserUpdateUsecase {

    private final UserValidator userValidator;
    private final CurrentUserProvider currentUserProvider;

    public UserUpdateUseCaseImpl(
            UserService userService,
            UserValidator userValidator,
            CurrentUserProvider currentUserProvider
    ) {
        super(userService);
        this.userValidator = userValidator;
        this.currentUserProvider = currentUserProvider;
    }

    @Override
    public void updateUser(UpdateUserRequest request) {
        String userId = currentUserProvider.requiredUserId();
        Context context = new Context();

        validateInputFields(request, context);
        if (!context.isSuccess()) {
            return;
        }

        if (request.getPhone() != null
                && StringUtils.hasText(request.getPhone())
                && userService.existsByPhone(userId, request.getPhone(), context)) {
            log.info("[userId: {}] Phone already exists: {}", userId, request.getPhone());
            context.setError(ErrorCode.PHONE_ALREADY_EXISTS);
            return;
        }

        User user = findExistsUser(userId, context);
        if (!context.isSuccess() || user == null) {
            return;
        }

        prepareUserToUpdate(request, user, userId);

        persistUser(user, userId, context);
    }

    private void persistUser(User user, String userId, Context context) {
        if (!context.isSuccess()) {
            return;
        }
        userService.update(user, context);
    }

    private void validateInputFields(UpdateUserRequest request, Context context) {
        if (!context.isSuccess()) {
            return;
        }

        if (request.getEmail() != null) {
            userValidator.validateEmail(request.getEmail(), context);
        }
        if (request.getPhone() != null) {
            userValidator.validatePhone(request.getPhone(), context);
        }
        if (request.getTelegramUsername() != null) {
            userValidator.validateTelegram(request.getTelegramUsername(), context);
        }
        if (request.getWhatsappNumber() != null) {
            userValidator.validateWhatsapp(request.getWhatsappNumber(), context);
        }
    }

    private void prepareUserToUpdate(UpdateUserRequest request, User user, String userId) {
        log.info("[userId: {}] Preparing user to update", userId);
        if (request.getEmail() != null) {
            user.setEmail(request.getEmail());
        }
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone());
        }
        if (request.getTelegramUsername() != null) {
            user.setTelegramUsername(request.getTelegramUsername());
        }
        if (request.getWhatsappNumber() != null) {
            user.setWhatsappNumber(request.getWhatsappNumber());
        }
        if (request.getActivity() != null) {
            user.setActivity(request.getActivity());
        }
    }
}
