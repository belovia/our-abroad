package ru.belov.ourabroad.web.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Description;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.belov.ourabroad.api.usecases.change.profile.UpdateMyProfileUseCase;
import ru.belov.ourabroad.api.usecases.change.user.ActivateUserUseCase;
import ru.belov.ourabroad.api.usecases.change.user.BlockUserUseCase;
import ru.belov.ourabroad.api.usecases.change.user.ChangeUserEmailUseCase;
import ru.belov.ourabroad.api.usecases.change.user.ChangeUserPasswordUseCase;
import ru.belov.ourabroad.api.usecases.change.user.ChangeUserPhoneUseCase;
import ru.belov.ourabroad.api.usecases.create.user.CreateUserUseCase;
import ru.belov.ourabroad.api.usecases.get.profile.GetMyProfileUseCase;
import ru.belov.ourabroad.api.usecases.get.user.GetUserByEmailUseCase;
import ru.belov.ourabroad.api.usecases.get.user.GetUserByIdUsecase;
import ru.belov.ourabroad.api.usecases.get.user.GetUserByPhoneUseCase;
import ru.belov.ourabroad.api.usecases.update.UserUpdateUsecase;
import ru.belov.ourabroad.web.dto.update.UpdateUserRequest;

import static ru.belov.ourabroad.api.usecases.create.user.CreateUserUseCase.Request;
import static ru.belov.ourabroad.api.usecases.create.user.CreateUserUseCase.Response;

/**
 * HTTP-адаптер {@code /api/users}: создание, чтение, обновление и смена контактов пользователя, профиль, блокировка.
 * Только вызывает use case; нормы доступа и ответов — в openspec/docs/ssot/identity.md и openspec/docs/ssot/http-and-errors.md.
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final UserUpdateUsecase userUpdateUsecase;
    private final GetUserByIdUsecase getUserByIdUsecase;
    private final GetUserByEmailUseCase getUserByEmailUseCase;
    private final GetUserByPhoneUseCase getUserByPhoneUseCase;
    private final ChangeUserEmailUseCase changeUserEmailUseCase;
    private final ChangeUserPasswordUseCase changeUserPasswordUseCase;
    private final ChangeUserPhoneUseCase changeUserPhoneUseCase;
    private final GetMyProfileUseCase getMyProfileUseCase;
    private final UpdateMyProfileUseCase updateMyProfileUseCase;
    private final BlockUserUseCase blockUserUseCase;
    private final ActivateUserUseCase activateUserUseCase;

    /** Создаёт пользователя через {@link CreateUserUseCase}. */
    @PostMapping
    public ResponseEntity<Response> create(@RequestBody Request request) {
        Response response = createUserUseCase.execute(request);
        return ResponseEntity.ok(response);
    }

    /** Возвращает пользователя по идентификатору. */
    @GetMapping("/userId/{userId}")
    @Description(value = "getByUserId")
    public ResponseEntity<GetUserByIdUsecase.Response> getById(@PathVariable("userId") String userId) {
        log.info("[userId: {}] GET /api/users/{}", userId);
        GetUserByIdUsecase.Response response = getUserByIdUsecase.execute(new GetUserByIdUsecase.Request(userId));
        return ResponseEntity.ok(response);
    }

    /** Возвращает пользователя по email. */
    @GetMapping("/email/{email}")
    public ResponseEntity<GetUserByEmailUseCase.Response> getByEmail(
            @PathVariable("email") String email
    ) {
        var response = getUserByEmailUseCase.execute(new GetUserByEmailUseCase.Request(email));
        return ResponseEntity.ok(response);
    }

    /** Возвращает пользователя по телефону. */
    @GetMapping("/by-phone")
    public ResponseEntity<GetUserByPhoneUseCase.Response> getByPhone(@RequestParam String phone) {
        log.info("GET /api/users/by-phone");
        var response = getUserByPhoneUseCase.execute(new GetUserByPhoneUseCase.Request(phone));
        return ResponseEntity.ok(response);
    }

    /** Возвращает профиль текущего пользователя. */
    @GetMapping("/me/profile")
    public ResponseEntity<GetMyProfileUseCase.Response> myProfile() {
        log.info("GET /api/users/me/profile");
        return ResponseEntity.ok(getMyProfileUseCase.execute());
    }

    /** Частично обновляет профиль текущего пользователя. */
    @PatchMapping("/me/profile")
    public ResponseEntity<UpdateMyProfileUseCase.Response> patchProfile(
            @RequestBody UpdateMyProfileUseCase.Request request
    ) {
        log.info("PATCH /api/users/me/profile");
        return ResponseEntity.ok(updateMyProfileUseCase.execute(request));
    }

    /** Частично обновляет учётные данные текущего пользователя. */
    @PatchMapping("/me")
    public ResponseEntity<Void> patchUser(@RequestBody UpdateUserRequest request) {
        log.info("PATCH /api/users/me");
        userUpdateUsecase.updateUser(request);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    /** Меняет email текущего пользователя. */
    @PutMapping("/me/email")
    public ResponseEntity<ChangeUserEmailUseCase.Response> changeEmail(@RequestBody ChangeEmailBody body) {
        log.info("PUT /api/users/me/email");
        var response = changeUserEmailUseCase.execute(
                new ChangeUserEmailUseCase.Request(body.newEmail())
        );
        return ResponseEntity.ok(response);
    }

    /** Меняет пароль текущего пользователя. */
    @PutMapping("/me/password")
    public ResponseEntity<ChangeUserPasswordUseCase.Response> changePassword(@RequestBody ChangePasswordBody body) {
        log.info("PUT /api/users/me/password");
        var response = changeUserPasswordUseCase.execute(
                new ChangeUserPasswordUseCase.Request(body.oldPassword(), body.newPassword())
        );
        return ResponseEntity.ok(response);
    }

    /** Меняет телефон текущего пользователя. */
    @PutMapping("/me/phone")
    public ResponseEntity<ChangeUserPhoneUseCase.Response> changePhone(@RequestBody ChangePhoneBody body) {
        log.info("PUT /api/users/me/phone");
        var response = changeUserPhoneUseCase.execute(
                new ChangeUserPhoneUseCase.Request(body.newPhone())
        );
        return ResponseEntity.ok(response);
    }

    /** Блокирует пользователя; доступно роли администратора. */
    @PatchMapping("/{userId}/block")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BlockUserUseCase.Response> block(@PathVariable("userId") String userId) {
        log.info("[userId: {}] PATCH /api/users/{}/block", userId, userId);
        return ResponseEntity.ok(blockUserUseCase.execute(new BlockUserUseCase.Request(userId)));
    }

    /** Снимает блокировку пользователя; доступно роли администратора. */
    @PatchMapping("/{userId}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ActivateUserUseCase.Response> activate(@PathVariable("userId") String userId) {
        log.info("[userId: {}] PATCH /api/users/{}/activate", userId, userId);
        return ResponseEntity.ok(activateUserUseCase.execute(new ActivateUserUseCase.Request(userId)));
    }

    /** Тело запроса смены email. */
    public record ChangeEmailBody(String newEmail) {
    }

    /** Тело запроса смены пароля. */
    public record ChangePasswordBody(String oldPassword, String newPassword) {
    }

    /** Тело запроса смены телефона. */
    public record ChangePhoneBody(String newPhone) {
    }
}
