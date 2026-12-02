package ru.belov.ourabroad.config.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import ru.belov.ourabroad.web.validators.ErrorCode;

import java.io.IOException;
import java.util.Map;

/**
 * Обработчик отказа в доступе: формирует ответ при недостатке прав.
 * Формат ответа — в openspec/docs/ssot/http-and-errors.md; роли — в openspec/docs/ssot/identity.md.
 */
@Component
@RequiredArgsConstructor
public class JwtAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper;

    @Override
    public void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException accessDeniedException
    ) throws IOException {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        objectMapper.writeValue(response.getOutputStream(), Map.of(
                "success", false,
                "code", ErrorCode.ACCESS_DENIED.getCode(),
                "message", ErrorCode.ACCESS_DENIED.getMessage()
        ));
    }
}
