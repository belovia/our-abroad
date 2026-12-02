# Design

## Context

См. proposal.md, раздел Why. `AcceptAnswerUseCaseImpl` уже есть: `execute(answerId, userId, Context)`, вызывает `AnswerService.acceptAnswer` (автор вопроса, clear предыдущего, no-op при том же id) и при `changed=true` начисляет `QaReputationRules` через `ReputationService.addPoints`. Интерфейса use case нет; контроллер не вызывает. Образец закрытого PATCH с `Response(success, message)` — `ConfirmBookingUseCase` / booking controller. `CurrentUserProvider` — в `AnswerQuestionUseCaseImpl`. `QaController` живёт на `/api`.

## Goals / Non-Goals

**Goals:**

- HTTP-вход к существующему сценарию без смены доменных правил и очков.
- Единый контракт use case как у соседних Q&A/booking сценариев.

**Non-Goals:**

- Не менять формулу очков и не отзывать очки у прежнего принятого.
- Не вводить unaccept без нового ответа.
- Не заводить отдельный контроллер — маршрут в `QaController`.

## Decisions

1. **Маршрут `PATCH /api/answers/{answerId}/accept`.** Выбран пользователем (вариант A). Альтернатива с `questionId` в пути отклонена: use case и сервис уже работают только по `answerId`.
2. **Всегда HTTP `200`.** Как остальной `QaController` и confirm booking; отказ — `success: false` в теле.
3. **Интерфейс `AcceptAnswerUseCase`.** `execute(Request(answerId)) → Response(success, message)`. Impl берёт `CurrentUserProvider.requiredUserId()`, создаёт `Context`, делегирует в текущую логику (или инлайнит её). Blank `answerId` → `REQUEST_VALIDATION_ERROR` до вызова сервиса.
4. **Ошибки как сейчас.** `ANSWER_NOT_FOUND`, `QUESTION_NOT_FOUND`, `PERMISSION_DENIED` («Недостаточно прав»), `REPUTATION_NOT_FOUND` если нет записи репутации при начислении — без смены текстов.
5. **Тесты.** Unit: обновить/добавить под новый контракт (успех, no-op, чужой, не найден, blank). MockMvc: 401 без токена; с токеном → 200 и вызов use case; `success: false` → всё равно 200.

## Risks / Trade-offs

- [Смена принятого не отзывает `+50` у прежнего автора] → Принято as-is; отдельный change при необходимости.
- [Нет репутации у автора → `REPUTATION_NOT_FOUND` после уже выставленного accepted] → Транзакция `@Transactional` откатит; поведение уже в use case.
- [Путь `/api/answers/...` рядом с `/api/questions/...`] → Допустимо: answerId глобален; SecurityConfig менять не нужно (`authenticated()`).

## Migration Plan

Только код и SSOT. Откат — убрать маршрут и вернуть прежний `execute(answerId, userId, Context)` без интерфейса.
