package ru.belov.ourabroad.web.dto.update;

import lombok.Getter;
import lombok.Setter;

/** Запрос смены пароля. */
@Getter
@Setter
public class UpdatePasswordRequest {
    private String userId;
    private String password;
}
