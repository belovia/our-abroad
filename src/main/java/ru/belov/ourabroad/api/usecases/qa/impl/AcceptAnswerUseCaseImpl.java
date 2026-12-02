package ru.belov.ourabroad.api.usecases.qa.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import ru.belov.ourabroad.api.usecases.qa.AcceptAnswerUseCase;
import ru.belov.ourabroad.api.usecases.qa.QaReputationRules;
import ru.belov.ourabroad.api.usecases.services.qa.AcceptAnswerResult;
import ru.belov.ourabroad.api.usecases.services.qa.AnswerService;
import ru.belov.ourabroad.api.usecases.services.reputation.ReputationService;
import ru.belov.ourabroad.config.security.CurrentUserProvider;
import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.web.validators.ErrorCode;

/** Реализация {@link AcceptAnswerUseCase}. */
@Service
@RequiredArgsConstructor
@Slf4j
public class AcceptAnswerUseCaseImpl implements AcceptAnswerUseCase {

    private final AnswerService answerService;
    private final ReputationService reputationService;
    private final CurrentUserProvider currentUserProvider;

    @Override
    @Transactional
    public Response execute(Request request) {
        Context context = new Context();
        String userId = currentUserProvider.requiredUserId();

        if (request == null || !StringUtils.hasText(request.answerId())) {
            log.error("Input answerId is null or empty");
            return errorResponse(ErrorCode.REQUEST_VALIDATION_ERROR.getMessage());
        }

        String answerId = request.answerId();
        log.info("[answerId: {}][userId: {}] Accept answer", answerId, userId);

        AcceptAnswerResult result = answerService.acceptAnswer(answerId, userId, context);
        if (!context.isSuccess() || result == null) {
            return errorResponse(context.getErrorMessage());
        }
        if (!result.changed()) {
            return new Response(true, ErrorCode.SUCCESS.getMessage());
        }

        reputationService.addPoints(
                result.answerAuthorId(),
                QaReputationRules.POINTS_ACCEPTED_ANSWER_AUTHOR,
                context
        );
        if (!context.isSuccess()) {
            return errorResponse(context.getErrorMessage());
        }
        reputationService.addPoints(
                result.questionAuthorId(),
                QaReputationRules.POINTS_ACCEPTED_ANSWER_QUESTION_AUTHOR,
                context
        );
        if (!context.isSuccess()) {
            return errorResponse(context.getErrorMessage());
        }

        return new Response(true, ErrorCode.SUCCESS.getMessage());
    }

    private static Response errorResponse(String message) {
        String safeMessage = StringUtils.hasText(message) ? message : ErrorCode.REQUEST_VALIDATION_ERROR.getMessage();
        return new Response(false, safeMessage);
    }
}
