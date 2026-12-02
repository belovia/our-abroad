package ru.belov.ourabroad.web.dto.update;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Запрос частичного обновления учётных данных пользователя; незаданные поля не меняются. */
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserRequest {

    private String email;
    private String phone;

    private String telegramUsername;
    private String whatsappNumber;
    private String activity;
}
