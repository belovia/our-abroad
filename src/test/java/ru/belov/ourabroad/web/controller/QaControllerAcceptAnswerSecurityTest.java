package ru.belov.ourabroad.web.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.belov.ourabroad.api.usecases.qa.AcceptAnswerUseCase;
import ru.belov.ourabroad.api.usecases.qa.AnswerQuestionUseCase;
import ru.belov.ourabroad.api.usecases.qa.CreateQuestionUseCase;
import ru.belov.ourabroad.api.usecases.qa.GetAnswersByQuestionUseCase;
import ru.belov.ourabroad.api.usecases.qa.GetQuestionByIdUseCase;
import ru.belov.ourabroad.api.usecases.qa.GetQuestionsUseCase;
import ru.belov.ourabroad.api.usecases.qa.VoteUseCase;
import ru.belov.ourabroad.config.security.JwtAccessDeniedHandler;
import ru.belov.ourabroad.config.security.JwtAuthenticationEntryPoint;
import ru.belov.ourabroad.config.security.JwtAuthenticationFilter;
import ru.belov.ourabroad.config.security.JwtService;
import ru.belov.ourabroad.config.security.SecurityConfig;
import ru.belov.ourabroad.web.validators.ErrorCode;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(QaController.class)
@Import({SecurityConfig.class, JwtAuthenticationFilter.class, JwtAuthenticationEntryPoint.class, JwtAccessDeniedHandler.class})
class QaControllerAcceptAnswerSecurityTest {

    private static final String ANSWER_ID = "a-1";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private CreateQuestionUseCase createQuestionUseCase;

    @MockitoBean
    private AnswerQuestionUseCase answerQuestionUseCase;

    @MockitoBean
    private AcceptAnswerUseCase acceptAnswerUseCase;

    @MockitoBean
    private VoteUseCase voteUseCase;

    @MockitoBean
    private GetQuestionsUseCase getQuestionsUseCase;

    @MockitoBean
    private GetQuestionByIdUseCase getQuestionByIdUseCase;

    @MockitoBean
    private GetAnswersByQuestionUseCase getAnswersByQuestionUseCase;

    @Test
    void WHEN_guestAccepts_THEN_401Unauthorized() throws Exception {
        mockMvc.perform(patch("/api/answers/{answerId}/accept", ANSWER_ID))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value(ErrorCode.UNAUTHORIZED.getCode()));

        verify(acceptAnswerUseCase, never()).execute(new AcceptAnswerUseCase.Request(ANSWER_ID));
    }

    @Test
    void WHEN_authenticatedAccepts_THEN_200AndUseCaseCalled() throws Exception {
        when(acceptAnswerUseCase.execute(new AcceptAnswerUseCase.Request(ANSWER_ID)))
                .thenReturn(new AcceptAnswerUseCase.Response(true, ErrorCode.SUCCESS.getMessage()));

        mockMvc.perform(patch("/api/answers/{answerId}/accept", ANSWER_ID)
                        .with(user("user-1").roles("USER")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        verify(acceptAnswerUseCase).execute(new AcceptAnswerUseCase.Request(ANSWER_ID));
    }

    @Test
    void WHEN_useCaseFails_THEN_still200() throws Exception {
        when(acceptAnswerUseCase.execute(new AcceptAnswerUseCase.Request(ANSWER_ID)))
                .thenReturn(new AcceptAnswerUseCase.Response(false, ErrorCode.PERMISSION_DENIED.getMessage()));

        mockMvc.perform(patch("/api/answers/{answerId}/accept", ANSWER_ID)
                        .with(user("user-1").roles("USER")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.message").value(ErrorCode.PERMISSION_DENIED.getMessage()));

        verify(acceptAnswerUseCase).execute(new AcceptAnswerUseCase.Request(ANSWER_ID));
    }
}
