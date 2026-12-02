# Proposal

## Why

`AcceptAnswerUseCaseImpl` уже принимает ответ (автор вопроса, смена принятого, очки `+50`/`+2`), но HTTP-маршрута нет (GAP-007): принятие снаружи не вызывается, хотя roadmap требует довести Q&A до «задать → ответить → проголосовать → принять».

## What Changes

- Закрытый маршрут `PATCH /api/answers/{answerId}/accept` в `QaController`: текущий пользователь как автор вопроса; ответ всегда `200` с `success`/`message` в теле (как остальной Q&A).
- Публичный контракт сценария: интерфейс `AcceptAnswerUseCase` с `Request`/`Response`, `CurrentUserProvider` вместо `userId` снаружи; существующие правила домена и репутации без изменений.
- Вне рамок: снятие принятия без выбора другого ответа; отзыв очков у прежнего принятого при смене; админское принятие; смена текстов `PERMISSION_DENIED` / `ACCESS_DENIED`.

## Capabilities

### New Capabilities

- `answer-acceptance`: автор вопроса принимает ответ через HTTP; начисление очков автору ответа и автору вопроса при реальной смене принятого.

### Modified Capabilities

- Нет. `account-blocking`, `phone-uniqueness`, `specialist-profile-deletion` к Q&A не относятся.

## Impact

- `AcceptAnswerUseCase` / `AcceptAnswerUseCaseImpl`: Request/Response, `CurrentUserProvider`.
- Web: `PATCH` в `QaController`; маршрут закрыт (`authenticated()`).
- SSOT после реализации: раздел «Принятие ответа» в `qa.md`, строка маршрута в `http-and-errors.md`, закрыть GAP-007 в `gaps.md`.
