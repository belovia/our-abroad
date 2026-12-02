package ru.belov.ourabroad.web.dto.qa;

import java.util.Set;

/** Тело запроса создания вопроса. */
public record CreateQuestionBody(String title, String content, Set<String> tags) {
}
