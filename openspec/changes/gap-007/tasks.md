# Tasks

## 1. Контракт сценария

- [x] 1.1 Ввести `AcceptAnswerUseCase` (`Request(answerId)`, `Response(success, message)`); переписать unit-тесты под новый контракт: успех + очки; no-op без очков; чужой → `PERMISSION_DENIED`; не найден → `ANSWER_NOT_FOUND`; blank → `REQUEST_VALIDATION_ERROR`. Прогон до реализации падает (или красный после смены сигнатуры).
- [x] 1.2 Реализовать impl: `CurrentUserProvider`, валидация id, делегирование в `AnswerService` + репутация как сейчас. Прогон тестов из 1.1 завершается успешно.

## 2. HTTP

- [x] 2.1 `PATCH /api/answers/{answerId}/accept` в `QaController`: всегда `200` с телом use case. MockMvc: без токена → `401`; с токеном → `200` и вызов use case; при `success: false` → всё равно `200`. Прогон завершается успешно.

## 3. Норма SSOT

- [x] 3.1 В `openspec/docs/ssot/qa.md` описать HTTP-принятие, очки, no-op и отказы; убрать отсылку к GAP-007; `last_updated` и Update Log.
- [x] 3.2 В `openspec/docs/ssot/http-and-errors.md` добавить `PATCH /api/answers/{answerId}/accept` (закрыт); в `gaps.md` закрыть GAP-007; Update Log.

## Workflow follow-up

- После ревью заархивировать change `gap-007`.
- Проверить, что `answer-acceptance` попала в `openspec/specs/`.
