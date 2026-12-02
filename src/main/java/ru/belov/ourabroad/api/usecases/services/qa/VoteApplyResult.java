package ru.belov.ourabroad.api.usecases.services.qa;

/**
 * Результат применения голоса: автор контента и изменение его репутации.
 * См. openspec/docs/ssot/qa.md и openspec/docs/ssot/reputation.md.
 */
public record VoteApplyResult(String contentAuthorId, int authorReputationDelta) {
}
