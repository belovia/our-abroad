package ru.belov.ourabroad.web.dto.qa;

/** Тело запроса создания ответа. */
public record CreateAnswerBody(String content, String specialistProfileId) {
}
