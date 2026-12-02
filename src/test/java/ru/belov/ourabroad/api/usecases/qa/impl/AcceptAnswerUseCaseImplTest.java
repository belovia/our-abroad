package ru.belov.ourabroad.api.usecases.qa.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import ru.belov.ourabroad.api.usecases.qa.AcceptAnswerUseCase;
import ru.belov.ourabroad.api.usecases.qa.QaReputationRules;
import ru.belov.ourabroad.api.usecases.services.qa.AcceptAnswerResult;
import ru.belov.ourabroad.api.usecases.services.qa.AnswerService;
import ru.belov.ourabroad.api.usecases.services.reputation.ReputationService;
import ru.belov.ourabroad.config.security.CurrentUserProvider;
import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.web.validators.ErrorCode;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = AcceptAnswerUseCaseImpl.class)
class AcceptAnswerUseCaseImplTest {

    private static final String ANSWER_ID = "a-1";
    private static final String USER_ID = "user-1";
    private static final String ANSWER_AUTHOR = "answer-author";
    private static final String QUESTION_AUTHOR = "question-author";

    @MockitoBean
    private AnswerService answerService;

    @MockitoBean
    private ReputationService reputationService;

    @MockitoBean
    private CurrentUserProvider currentUserProvider;

    @Autowired
    private AcceptAnswerUseCase useCase;

    @BeforeEach
    void stubUser() {
        when(currentUserProvider.requiredUserId()).thenReturn(USER_ID);
    }

    @Test
    void WHEN_successAccept_THEN_reputationAddedAndSuccess() {
        when(answerService.acceptAnswer(eq(ANSWER_ID), eq(USER_ID), any(Context.class)))
                .thenReturn(new AcceptAnswerResult(ANSWER_AUTHOR, QUESTION_AUTHOR, true));
        doNothing().when(reputationService).addPoints(anyString(), anyInt(), any(Context.class));

        AcceptAnswerUseCase.Response response = useCase.execute(new AcceptAnswerUseCase.Request(ANSWER_ID));

        assertThat(response.success()).isTrue();
        assertThat(response.message()).isEqualTo(ErrorCode.SUCCESS.getMessage());
        verify(reputationService).addPoints(
                eq(ANSWER_AUTHOR),
                eq(QaReputationRules.POINTS_ACCEPTED_ANSWER_AUTHOR),
                any(Context.class)
        );
        verify(reputationService).addPoints(
                eq(QUESTION_AUTHOR),
                eq(QaReputationRules.POINTS_ACCEPTED_ANSWER_QUESTION_AUTHOR),
                any(Context.class)
        );
    }

    @Test
    void WHEN_answerNotFound_THEN_noReputation() {
        when(answerService.acceptAnswer(eq(ANSWER_ID), eq(USER_ID), any(Context.class)))
                .thenAnswer(invocation -> {
                    Context ctx = invocation.getArgument(2);
                    ctx.setError(ErrorCode.ANSWER_NOT_FOUND);
                    return null;
                });

        AcceptAnswerUseCase.Response response = useCase.execute(new AcceptAnswerUseCase.Request(ANSWER_ID));

        assertThat(response.success()).isFalse();
        assertThat(response.message()).isEqualTo(ErrorCode.ANSWER_NOT_FOUND.getMessage());
        verify(reputationService, never()).addPoints(anyString(), anyInt(), any());
    }

    @Test
    void WHEN_permissionDenied_THEN_noReputation() {
        when(answerService.acceptAnswer(eq(ANSWER_ID), eq(USER_ID), any(Context.class)))
                .thenAnswer(invocation -> {
                    Context ctx = invocation.getArgument(2);
                    ctx.setError(ErrorCode.PERMISSION_DENIED);
                    return null;
                });

        AcceptAnswerUseCase.Response response = useCase.execute(new AcceptAnswerUseCase.Request(ANSWER_ID));

        assertThat(response.success()).isFalse();
        assertThat(response.message()).isEqualTo(ErrorCode.PERMISSION_DENIED.getMessage());
        verify(reputationService, never()).addPoints(anyString(), anyInt(), any());
    }

    @Test
    void WHEN_sameAnswerAlreadyAccepted_THEN_noOpAndNoReputation() {
        when(answerService.acceptAnswer(eq(ANSWER_ID), eq(USER_ID), any(Context.class)))
                .thenReturn(new AcceptAnswerResult(ANSWER_AUTHOR, QUESTION_AUTHOR, false));

        AcceptAnswerUseCase.Response response = useCase.execute(new AcceptAnswerUseCase.Request(ANSWER_ID));

        assertThat(response.success()).isTrue();
        assertThat(response.message()).isEqualTo(ErrorCode.SUCCESS.getMessage());
        verify(reputationService, never()).addPoints(anyString(), anyInt(), any());
    }

    @Test
    void WHEN_blankAnswerId_THEN_validationError() {
        AcceptAnswerUseCase.Response response = useCase.execute(new AcceptAnswerUseCase.Request("  "));

        assertThat(response.success()).isFalse();
        assertThat(response.message()).isEqualTo(ErrorCode.REQUEST_VALIDATION_ERROR.getMessage());
        verify(answerService, never()).acceptAnswer(anyString(), anyString(), any());
        verify(reputationService, never()).addPoints(anyString(), anyInt(), any());
    }
}
