package ru.belov.ourabroad.poi.storage.helper;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Преобразование набора тегов вопроса в строку хранения и обратно.
 * См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/qa.md.
 */
public final class QaTagsHelper {

    private static final String SEP = "|";

    private QaTagsHelper() {}

    /** Сериализует теги в одну строку для колонки. */
    public static String serialize(Set<String> tags) {
        if (tags == null || tags.isEmpty()) {
            return "";
        }
        return tags.stream()
                .map(String::trim)
                .map(String::toLowerCase)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.joining(SEP));
    }

    /** Разбирает строку из колонки в набор тегов. */
    public static Set<String> deserialize(String raw) {
        if (raw == null || raw.isBlank()) {
            return new LinkedHashSet<>();
        }
        return Arrays.stream(raw.split("\\" + SEP, -1))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }
}
