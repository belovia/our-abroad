# answer-acceptance Specification

## Purpose

Даёт автору вопроса принять ответ через API, сменить принятый ответ и начислить очки репутации при реальной смене.

## Requirements

### Requirement: Question author can accept an answer
Система MUST принимать ответ текущего пользователя по `PATCH /api/answers/{answerId}/accept`, если он автор вопроса этого ответа.

#### Scenario: Author accepts an answer
- **WHEN** автор вопроса вызывает `PATCH /api/answers/{answerId}/accept` для ответа на свой вопрос, который ещё не принят
- **THEN** ответ `200`, `success` равен true, у ответа `accepted` равен true

### Requirement: Accepting awards reputation points
При успешной смене принятого ответа система MUST начислить автору ответа `50` очков и автору вопроса `2` очка репутации.

#### Scenario: First accept awards points
- **WHEN** автор вопроса впервые принимает ответ
- **THEN** автору ответа добавлено `50` очков, автору вопроса — `2`

### Requirement: Switching accepted answer clears the previous one
Система MUST снимать флаг `accepted` с прежнего принятого ответа того же вопроса при принятии другого.

#### Scenario: Switch to another answer
- **WHEN** у вопроса уже есть принятый ответ A и автор принимает ответ B того же вопроса
- **THEN** у A `accepted` равен false, у B `accepted` равен true, очки начисляются за принятие B

### Requirement: Re-accepting the same answer is a no-op
Система MUST отвечать успехом без начисления очков, если тот же ответ уже принят.

#### Scenario: Same answer already accepted
- **WHEN** автор вопроса повторно вызывает accept для уже принятого ответа
- **THEN** ответ `200`, `success` равен true, очки не начисляются повторно

### Requirement: Only the question author may accept
Система MUST отклонять принятие чужого вопроса текстом «Недостаточно прав».

#### Scenario: Non-author tries to accept
- **WHEN** аутентифицированный пользователь, не автор вопроса, вызывает `PATCH /api/answers/{answerId}/accept`
- **THEN** ответ `200`, `success` равен false, сообщение «Недостаточно прав», `accepted` не меняется

### Requirement: Missing answer or blank id is rejected
Система MUST отклонять неизвестный `answerId` текстом «Ответ не найден» и пустой идентификатор текстом «Ошибка валидации запроса».

#### Scenario: Unknown answer
- **WHEN** автор вызывает accept с несуществующим `answerId`
- **THEN** ответ `200`, `success` равен false, сообщение «Ответ не найден»

#### Scenario: Blank answer id
- **WHEN** сценарий принятия вызывается с пустым или blank `answerId`
- **THEN** `success` равен false, сообщение «Ошибка валидации запроса», принятие не выполняется

### Requirement: Accept endpoint requires authentication
Система MUST требовать access-токен для `PATCH /api/answers/{answerId}/accept`.

#### Scenario: Unauthenticated accept
- **WHEN** клиент вызывает `PATCH /api/answers/{answerId}/accept` без действительного access-токена
- **THEN** ответ `401`, принятие не выполняется
