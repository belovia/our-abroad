package ru.belov.ourabroad.poi.storage.helper;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Сборка карты параметров JDBC для репозиториев: {@code null} не отбрасывается, а логируется.
 * См. openspec/docs/ssot/persistence.md.
 */
@Component
@Slf4j
public class ParamHelper {

    /**
     * Кладёт параметр в карту. При {@code null} пишет предупреждение с {@code userId}.
     */
    public void putParam(Map<String, Object> params,
                         String name,
                         Object value,
                         String userId) {

        if (value == null) {
            if (userId != null) {
                log.warn("[user_id: {}] null sql param '{}'", userId, name);
            } else {
                log.warn("[user_id: unknown] null sql param '{}'", name);
            }
        }

        params.put(name, value);
    }

    /**
     * Кладёт параметр в карту. При {@code null} пишет ошибку в лог без идентификатора пользователя.
     */
    public void putParam(Map<String, Object> params,
                         String name,
                         Object value) {

        if (value == null) {
            log.error("[parameterName: {} ] parameter value is null", name);
        }

        params.put(name, value);
    }

    /**
     * Требует заданный {@code userId} перед действием репозитория.
     * Иначе логирует и бросает {@link IllegalArgumentException}.
     */
    public void requireUserId(String userId, String action) {
        if (userId == null) {
            log.error(
                    "[user_id: null] userId is null for action: {}",
                    action
            );
            throw new IllegalArgumentException("userId must not be null");
        }
    }
}
