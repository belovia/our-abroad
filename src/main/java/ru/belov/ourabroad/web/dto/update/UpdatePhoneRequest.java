package ru.belov.ourabroad.web.dto.update;

import lombok.Getter;
import lombok.Setter;

/** Запрос смены телефона. */
@Getter
@Setter
public class UpdatePhoneRequest {
    private String userId;
    private String phone;
}
