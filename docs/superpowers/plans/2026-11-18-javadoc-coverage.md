# Javadoc Coverage Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Покрыть `src/main` русским Javadoc (роль + указатель на SSOT) и `package-info` по слоям/доменам для человека и агентов.

**Architecture:** Сначала канонический стандарт и эталонный вертикальный срез auth/login; дальше волны по доменам SSOT. Норма поведения не копируется — только ссылки на `openspec/docs/ssot/`.

**Tech Stack:** Java 21, Spring Boot 3.4.3, существующая нарезка пакетов `web` / `api` / `core` / `poi` / `config`. Документация — Javadoc + `docs/agents/javadoc.md`.

**Spec:** `docs/superpowers/specs/2026-11-18-javadoc-coverage-design.md`

## Global Constraints

- Язык Javadoc: **русский**
- Связь с SSOT: **только роль + ссылка**, без копирования статусов, HTTP-кодов, текстов `ErrorCode`
- Scope: **только `src/main`**; `src/test` не трогать
- Глубина: публичные контракты + ключевые `*Impl` (неочевидные шаги/инварианты); DTO/`*Sql`/`*RowMapper` — **одна строка на класс**
- Не создавать пустые пакеты ради docs
- Коммит делать **только если пользователь явно попросил** в текущем запросе; иначе остановиться на review волны
- Не менять поведение кода — только комментарии/`package-info`/агентские docs

---

## File map (создаётся / правится)

| Артефакт | Роль |
|---|---|
| `docs/agents/javadoc.md` | Канон стиля Javadoc для репо |
| `AGENTS.md` | Указатель на стандарт |
| `**/package-info.java` | Роль пакета + направление вызовов + SSOT |
| Классы/интерфейсы в волнах ниже | Class/method Javadoc по стандарту |

---

### Task 0: Стандарт Javadoc + указатель в AGENTS

**Files:**
- Create: `docs/agents/javadoc.md`
- Modify: `AGENTS.md`

**Interfaces:**
- Consumes: решения из `docs/superpowers/specs/2026-11-18-javadoc-coverage-design.md`
- Produces: канон, на который ссылаются все последующие задачи

- [ ] **Step 1: Создать `docs/agents/javadoc.md`**

Содержимое файла (целиком):

```markdown
# Javadoc

Как писать Javadoc в `src/main` этого репо. Норма продукта — в `SSOT.md` → `openspec/docs/ssot/`; комментарии её не заменяют.

## Цель

Коротко сказать **роль** типа/метода и **куда смотреть норму**. Без копирования статусов, HTTP-кодов и текстов `ErrorCode`.

## Язык

Русский. Имена типов и методов в тексте — как в коде.

## Класс / интерфейс

1. Одна фраза: роль в слое.
2. Если есть доменные правила — ссылка на тему SSOT (`См. openspec/docs/ssot/<topic>.md`).
3. Не пересказывать правила из SSOT.

## Публичный метод контракта

- Зачем вызывать / что делает на уровне сценария.
- `@param` / `@return` — только если имя не говорит само.
- Ошибки: через `Context` / `ErrorCode`, см. `openspec/docs/ssot/http-and-errors.md` (без копирования строк).
- У use case методов сценария (`register`, `login`, `execute`, …) и у методов сервиса с бизнес-шагом Javadoc обязателен.

## `*Impl`

- Class-level: «Реализация `Foo`.»
- Методы — только при неочевидном порядке шагов или инварианте.

## DTO / `*Sql` / `*RowMapper`

Одна строка на класс. Методы не документировать, если сигнатура очевидна.

## `package-info`

2–4 предложения: роль пакета, кто кого вызывает, ссылка на `openspec/docs/ssot/layers.md` и/или тему домена.

## Вне scope

`src/test`, private-члены, Lombok-геттеры, пустые пакеты «для docs».
```

- [ ] **Step 2: Добавить указатель в `AGENTS.md`**

После блока `### Domain docs` добавить:

```markdown
### Javadoc

Стиль комментариев в `src/main`: `docs/agents/javadoc.md`. Норма поведения — в SSOT, не в Javadoc.
```

- [ ] **Step 3: Проверить стандарт**

Открыть оба файла и убедиться: нет копипасты правил SSOT; указатель в `AGENTS.md` ведёт на `docs/agents/javadoc.md`.

- [ ] **Step 4: Commit (только по просьбе пользователя)**

Если пользователь попросил закоммитить:

```bash
git add docs/agents/javadoc.md AGENTS.md
git commit -m "$(cat <<'EOF'
docs: add Javadoc standard for src/main

EOF
)"
```

Иначе: показать diff и ждать.

---

### Task 1: `package-info` слоёв

**Files:**
- Create:
  - `src/main/java/ru/belov/ourabroad/web/package-info.java`
  - `src/main/java/ru/belov/ourabroad/web/controller/package-info.java`
  - `src/main/java/ru/belov/ourabroad/web/dto/package-info.java`
  - `src/main/java/ru/belov/ourabroad/web/validators/package-info.java`
  - `src/main/java/ru/belov/ourabroad/api/usecases/package-info.java`
  - `src/main/java/ru/belov/ourabroad/api/usecases/services/package-info.java`
  - `src/main/java/ru/belov/ourabroad/api/dto/package-info.java`
  - `src/main/java/ru/belov/ourabroad/core/domain/package-info.java`
  - `src/main/java/ru/belov/ourabroad/core/enums/package-info.java`
  - `src/main/java/ru/belov/ourabroad/core/security/package-info.java`
  - `src/main/java/ru/belov/ourabroad/poi/storage/package-info.java`
  - `src/main/java/ru/belov/ourabroad/config/package-info.java`
  - `src/main/java/ru/belov/ourabroad/config/security/package-info.java`

**Interfaces:**
- Consumes: `docs/agents/javadoc.md`, `openspec/docs/ssot/layers.md`
- Produces: слойные `package-info` как якоря навигации

- [ ] **Step 1: Создать `web/package-info.java`**

```java
/**
 * HTTP-адаптер: контроллеры, web-DTO и валидаторы входа.
 * Контроллер вызывает use case и отдаёт ответ сценария.
 * См. openspec/docs/ssot/layers.md и openspec/docs/ssot/http-and-errors.md.
 */
package ru.belov.ourabroad.web;
```

- [ ] **Step 2: Создать `web/controller/package-info.java`**

```java
/**
 * REST-контроллеры. Тонкий слой: маппинг HTTP → use case → {@code ResponseEntity}.
 * Маршруты и доступ — в openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.web.controller;
```

- [ ] **Step 3: Создать `web/dto/package-info.java`**

```java
/**
 * Тела HTTP-запросов и ответов контроллеров.
 * Не содержат бизнес-логики; правила полей — через validators и SSOT темы.
 * См. openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.web.dto;
```

- [ ] **Step 4: Создать `web/validators/package-info.java`**

```java
/**
 * Проверки входных полей и каталог {@code ErrorCode}.
 * Тексты ошибок и HTTP — в openspec/docs/ssot/http-and-errors.md, сюда не копировать.
 * См. openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.web.validators;
```

- [ ] **Step 5: Создать `api/usecases/package-info.java`**

```java
/**
 * Сценарии приложения: интерфейсы {@code *UseCase} и их {@code *UseCaseImpl}.
 * Транзакция ставится на методе сценария, где есть {@code @Transactional}.
 * См. openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.api.usecases;
```

- [ ] **Step 6: Создать `api/usecases/services/package-info.java`**

```java
/**
 * Шаги сценария над доменом и репозиторием.
 * Use case оркестрирует сервисы; сервисы не ходят в HTTP.
 * См. openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.api.usecases.services;
```

- [ ] **Step 7: Создать `api/dto/package-info.java`**

```java
/**
 * DTO между слоями api (не HTTP web.dto).
 * Перенос данных сценария без доменного поведения.
 * См. openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.api.dto;
```

- [ ] **Step 8: Создать `core/domain/package-info.java`**

```java
/**
 * Доменные сущности, фабрики и {@code Context} исхода сценария.
 * Инварианты и статусы — в темах openspec/docs/ssot/, не дублировать здесь.
 * См. openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.core.domain;
```

- [ ] **Step 9: Создать `core/enums/package-info.java`**

```java
/**
 * Перечисления статусов и типов домена.
 * Смысл значений — в соответствующей теме openspec/docs/ssot/.
 * См. openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.core.enums;
```

- [ ] **Step 10: Создать `core/security/package-info.java`**

```java
/**
 * Константы ролей приложения ({@code ROLE_USER}, {@code ROLE_ADMIN}).
 * См. openspec/docs/ssot/identity.md и openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.core.security;
```

- [ ] **Step 11: Создать `poi/storage/package-info.java`**

```java
/**
 * JDBC-репозитории, SQL, row-mapper'ы и исключения хранения.
 * Таблицы Liquibase — в openspec/docs/ssot/persistence.md.
 * См. openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.poi.storage;
```

- [ ] **Step 12: Создать `config/package-info.java`**

```java
/**
 * Конфигурация Spring: OpenAPI, JDBC, ObjectMapper, path matching.
 * Цепочка безопасности — в подпакете {@code config.security}.
 * См. openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.config;
```

- [ ] **Step 13: Создать `config/security/package-info.java`**

```java
/**
 * JWT-фильтр, SecurityFilterChain, текущий пользователь, свойства токена.
 * Сессия и роли — в openspec/docs/ssot/identity.md.
 * См. openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.config.security;
```

- [ ] **Step 14: Verify**

```bash
find src/main/java/ru/belov/ourabroad -name 'package-info.java' | sort
```

Expected: ровно 13 путей из списка Files выше.

- [ ] **Step 15: Commit (только по просьбе пользователя)**

```bash
git add src/main/java/ru/belov/ourabroad/**/package-info.java
git commit -m "$(cat <<'EOF'
docs: add layer package-info for navigation

EOF
)"
```

---

### Task 2: Эталонный срез auth/login (волна 0)

**Files:**
- Create:
  - `src/main/java/ru/belov/ourabroad/api/usecases/auth/package-info.java`
  - `src/main/java/ru/belov/ourabroad/api/usecases/services/auth/package-info.java`
- Modify:
  - `src/main/java/ru/belov/ourabroad/web/controller/AuthController.java`
  - `src/main/java/ru/belov/ourabroad/api/usecases/auth/AuthenticationUseCase.java`
  - `src/main/java/ru/belov/ourabroad/api/usecases/auth/impl/AuthenticationUseCaseImpl.java`
  - `src/main/java/ru/belov/ourabroad/api/usecases/services/auth/AuthService.java`
  - `src/main/java/ru/belov/ourabroad/api/usecases/services/auth/impl/AuthServiceImpl.java`
  - `src/main/java/ru/belov/ourabroad/core/domain/User.java`
  - `src/main/java/ru/belov/ourabroad/poi/storage/UserRepository.java`
  - `src/main/java/ru/belov/ourabroad/poi/storage/impl/UserRepositoryImpl.java`
  - `src/main/java/ru/belov/ourabroad/poi/storage/sql/UserSql.java`
  - `src/main/java/ru/belov/ourabroad/poi/storage/mappers/UserRowMapper.java`

**Interfaces:**
- Consumes: стандарт Task 0, layer `package-info` Task 1, `openspec/docs/ssot/identity.md`
- Produces: эталон стиля для всех следующих волн

- [ ] **Step 1: `api/usecases/auth/package-info.java`**

```java
/**
 * Сценарии регистрации, логина и обновления сессии.
 * Контроллер {@code AuthController} вызывает эти use case.
 * См. openspec/docs/ssot/identity.md.
 */
package ru.belov.ourabroad.api.usecases.auth;
```

- [ ] **Step 2: `api/usecases/services/auth/package-info.java`**

```java
/**
 * Шаги аутентификации и ротации refresh-токена для auth-сценариев.
 * См. openspec/docs/ssot/identity.md и openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.api.usecases.services.auth;
```

- [ ] **Step 3: Javadoc на `AuthController`**

В начало класса (перед `public class AuthController`):

```java
/**
 * HTTP-вход в auth: register, login, refresh, logout.
 * Делегирует в {@link AuthenticationUseCase} и {@link RefreshTokenUseCase}.
 * См. openspec/docs/ssot/identity.md и openspec/docs/ssot/http-and-errors.md.
 */
```

На методы:

```java
    /** Регистрация пользователя и выдача пары токенов. */
    @PostMapping("/register")
    ...

    /** Логин по email/паролю и выдача пары токенов. */
    @PostMapping("/login")
    ...

    /** Обновление access-токена по refresh. */
    @PostMapping("/refresh")
    ...

    /** Инвалидация refresh-токена (logout). */
    @PostMapping("/logout")
    ...
```

- [ ] **Step 4: Javadoc на `AuthenticationUseCase`**

```java
/**
 * Сценарии регистрации и логина.
 * Ошибки — через сообщение в {@link AuthResponse}; коды см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md.
 */
public interface AuthenticationUseCase {

    /** Создаёт пользователя, профиль и выдаёт access/refresh. */
    AuthResponse register(RegisterRequest request);

    /** Проверяет учётные данные и выдаёт access/refresh. */
    AuthResponse login(LoginRequest request);
```

Records `RegisterRequest` / `LoginRequest` / `AuthResponse` — class-level одна строка каждый, например:

```java
    /** Входные данные регистрации. */
    record RegisterRequest(...) {}

    /** Входные данные логина. */
    record LoginRequest(...) {}

    /** Исход auth-сценария: флаги успеха и токены. */
    record AuthResponse(...) {}
```

- [ ] **Step 5: Javadoc на `AuthenticationUseCaseImpl`**

Class-level:

```java
/**
 * Реализация {@link AuthenticationUseCase}.
 * Register: валидация → уникальность email/phone → сохранение User → пустой Profile → токены.
 * Login: {@link AuthService} → JWT + refresh.
 */
```

Методы `register`/`login` не дублировать, если class-level уже описывает порядок (по стандарту `*Impl`).

- [ ] **Step 6: Javadoc на `AuthService` / `AuthServiceImpl`**

`AuthService`:

```java
/**
 * Проверка email/пароля и статуса пользователя для логина.
 * См. openspec/docs/ssot/identity.md.
 */
public interface AuthService {

    /**
     * Возвращает пользователя при верных учётных данных; иначе пишет ошибку в {@code context}.
     */
    User authenticateByEmailAndPassword(String email, String rawPassword, Context context);
}
```

`AuthServiceImpl` — class-level «Реализация {@link AuthService}.»; метод — только если нужно подчеркнуть порядок статусов (ACTIVE / BLOCKED) со ссылкой на identity.md, без копирования текстов ошибок.

- [ ] **Step 7: Javadoc на `User`, `UserRepository`, impl/sql/mapper**

`User`:

```java
/**
 * Учётная запись: контакты, статус, роли, метки входа.
 * См. openspec/docs/ssot/identity.md.
 */
```

`UserRepository`:

```java
/**
 * Хранение {@link User}: поиск, сохранение, смена статуса и last login.
 * См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/identity.md.
 */
```

Публичные методы репозитория — краткий Javadoc на каждый (`findById`, `findByEmail`, `save`, …).

`UserRepositoryImpl` — «Реализация {@link UserRepository}.»

`UserSql` — «SQL-константы для таблицы пользователей.»

`UserRowMapper` — «Маппинг строки ResultSet → {@link User}.»

- [ ] **Step 8: Verify эталона**

Checklist:
1. Все файлы Task 2 имеют русский class-level Javadoc.
2. Есть ссылки на `identity.md` / `http-and-errors.md` / `persistence.md` где уместно.
3. Нет вставленных текстов `ErrorCode.*`.
4. `package-info` auth + services.auth на месте.

```bash
rg -L "/\*\*" src/main/java/ru/belov/ourabroad/web/controller/AuthController.java \
  src/main/java/ru/belov/ourabroad/api/usecases/auth/AuthenticationUseCase.java \
  src/main/java/ru/belov/ourabroad/api/usecases/services/auth/AuthService.java \
  src/main/java/ru/belov/ourabroad/core/domain/User.java \
  src/main/java/ru/belov/ourabroad/poi/storage/UserRepository.java
```

Expected: пустой вывод (у каждого файла есть `/**`).

- [ ] **Step 9: Commit (только по просьбе пользователя)**

```bash
git add src/main/java/ru/belov/ourabroad/web/controller/AuthController.java \
  src/main/java/ru/belov/ourabroad/api/usecases/auth \
  src/main/java/ru/belov/ourabroad/api/usecases/services/auth \
  src/main/java/ru/belov/ourabroad/core/domain/User.java \
  src/main/java/ru/belov/ourabroad/poi/storage/UserRepository.java \
  src/main/java/ru/belov/ourabroad/poi/storage/impl/UserRepositoryImpl.java \
  src/main/java/ru/belov/ourabroad/poi/storage/sql/UserSql.java \
  src/main/java/ru/belov/ourabroad/poi/storage/mappers/UserRowMapper.java
git commit -m "$(cat <<'EOF'
docs: add auth/login Javadoc reference slice

EOF
)"
```

---

### Task 3: Волна 1 — Identity (остаток)

**Files (документировать по стандарту; эталон Task 2 не переписывать без дрейфа):**

Controllers / validators:
- `web/controller/UserController.java`
- `web/validators/ErrorCode.java`
- `web/validators/FieldValidator.java`
- `web/validators/UserValidator.java`

Auth remainder:
- `api/usecases/auth/RefreshTokenUseCase.java`
- `api/usecases/auth/impl/RefreshTokenUseCaseImpl.java`
- `api/usecases/services/auth/RefreshTokenService.java`
- `api/usecases/services/auth/impl/RefreshTokenServiceImpl.java`
- `api/usecases/services/auth/RefreshRotationResult.java`

User use cases + service:
- `api/usecases/AbstractUserUseCase.java`
- `api/usecases/create/user/CreateUserUseCase.java` (+ impl)
- `api/usecases/get/user/GetUserByIdUsecase.java`, `GetUserByEmailUseCase.java`, `GetUserByPhoneUseCase.java` (+ impls)
- `api/usecases/change/user/ActivateUserUseCase.java`, `BlockUserUseCase.java`, `ChangeUserEmailUseCase.java`, `ChangeUserPasswordUseCase.java`, `ChangeUserPhoneUseCase.java` (+ impls)
- `api/usecases/update/UserUpdateUsecase.java` (+ impl)
- `api/usecases/services/user/UserService.java` (+ impl)
- Create `api/usecases/create/user/package-info.java`, `get/user/package-info.java`, `change/user/package-info.java`, `services/user/package-info.java`, `update/package-info.java` если пакет трогаем

Profile:
- `api/usecases/get/profile/*`, `change/profile/*`, `services/profile/*` (+ package-info)
- `core/domain/Profile.java`, `ProfileFactory.java`
- `poi/storage/ProfileRepository.java` (+ impl, sql, mapper)

Domain / security / persistence identity:
- `core/domain/UserFactory.java`, `RefreshToken.java`, `RefreshTokenFactory.java`, `Context.java`
- `core/enums/UserStatus.java`
- `core/security/AppRoles.java`
- `poi/storage/RefreshTokenRepository.java` (+ impl, sql, mapper)
- `poi/storage/exceptions/UserAlreadyExistsException.java`, `UserNotFoundException.java`, `ValidationException.java`

Config security (весь пакет — часть identity):
- все файлы в `config/security/*.java` (кроме уже описанного `package-info`)

Web/api DTO identity:
- `web/dto/UserProfileView.java`
- `web/dto/update/UpdateEmailRequest.java`, `UpdatePasswordRequest.java`, `UpdatePhoneRequest.java`, `UpdateProfileCommand.java`, `UpdateProfileRequest.java`, `UpdateUserRequest.java`
- `api/dto/user/*` (все файлы в каталоге)

**SSOT links for this wave:** `identity.md`, `http-and-errors.md`, `persistence.md`, `layers.md`

- [ ] **Step 1: Добавить доменные `package-info` для пакетов волны**

Шаблон (подставить имя пакета и одну фразу роли):

```java
/**
 * <роль пакета одной фразой>.
 * См. openspec/docs/ssot/identity.md и openspec/docs/ssot/layers.md.
 */
package ru.belov.ourabroad.<пакет>;
```

- [ ] **Step 2: Пройти список Files сверху вниз**

Для каждого файла:
1. Прочитать тип и соседний SSOT.
2. Добавить class-level Javadoc (роль + ссылка).
3. Контрактные публичные методы сценария/сервиса — короткий Javadoc.
4. `*Impl` — class-level; методы только если неочевидно.
5. DTO/sql/mapper — одна строка.
6. Существующий `/**` привести к стандарту (русский, без копипасты ErrorCode).

- [ ] **Step 3: Verify волны**

```bash
# Файлы волны без какого-либо Javadoc-блока (должны быть пусто для контрактов)
rg -L "/\*\*" \
  src/main/java/ru/belov/ourabroad/web/controller/UserController.java \
  src/main/java/ru/belov/ourabroad/api/usecases/services/user/UserService.java \
  src/main/java/ru/belov/ourabroad/config/security/SecurityConfig.java \
  src/main/java/ru/belov/ourabroad/core/domain/Context.java \
  src/main/java/ru/belov/ourabroad/core/domain/Profile.java
```

Expected: пустой вывод.

Ручной checklist done criteria из спеки (6 пунктов).

- [ ] **Step 4: Commit (только по просьбе пользователя)**

```bash
git commit -m "$(cat <<'EOF'
docs: add identity-domain Javadoc wave

EOF
)"
```

(после `git add` только файлов этой волны)

---

### Task 4: Волна 2 — Specialists (+ services, reviews)

**Files:**
- Controllers: `SpecialistProfileController`, `SpecialistServiceController`, `SpecialistReviewController`
- Use cases: все под `*specialistprofile*`, `*specialistservice*`, `*review*` (+ package-info)
- Services: `services/specialistprofile/*`, `services/specialistservice/*`
- Domain: `SpecialistProfile`, `SpecialistProfileFactory`, `SpecialistService`, `SpecialistServiceFactory`, `SpecialistReview`, `SpecialistReviewFactory`
- POI: `SpecialistProfileRepository*`, `SpecialistServiceRepository*`, `SpecialistReviewRepository*` (+ sql, mapper, exceptions профиля/услуги)
- DTO: `web/dto/change/ChangeSpecialistProfileRequest.java`, `SpecialistServiceDto.java`, `api/dto/specialist/*`
- **Не включать** booking use cases с «Specialist» в имени — они в волне 3

**SSOT:** `specialists.md`, `http-and-errors.md`, `persistence.md`

- [ ] **Step 1: `package-info` для пакетов волны** (шаблон как в Task 3, тема `specialists.md`)
- [ ] **Step 2: Документировать каждый файл из Files** по правилам Task 0
- [ ] **Step 3: Verify** — `rg -L "/\*\*"` по контроллерам/сервисам/репозиториям волны; checklist спеки
- [ ] **Step 4: Commit только по просьбе** — message `docs: add specialists-domain Javadoc wave`

---

### Task 5: Волна 3 — Bookings

**Files:**
- `web/controller/BookingController.java`
- `web/dto/BookingResponse.java`, `CreateBookingRequest.java`
- Use cases: `create/booking/*`, `change/booking/*`, `get/booking/*` (+ package-info)
- `services/booking/*`
- Domain: `Booking.java`, `BookingFactory.java`
- Enum: `BookingStatus.java`
- POI: `BookingRepository*` (+ sql, mapper)

**SSOT:** `bookings.md`

- [ ] **Step 1: `package-info` пакетов волны**
- [ ] **Step 2: Javadoc по стандарту на каждый файл Files**
- [ ] **Step 3: Verify** (`rg -L` + checklist)
- [ ] **Step 4: Commit только по просьбе** — `docs: add bookings-domain Javadoc wave`

---

### Task 6: Волна 4 — Reputation

**Files:**
- `web/controller/ReputationController.java`
- Use cases: `create/reputation/*`, `change/reputation/*`, `get/reputation/*`
- `services/reputation/*`
- Domain: `Reputation.java`, `ReputationFactory.java`
- POI: `ReputationRepository*` (+ sql, mapper)
- `api/dto/reputation/*`
- `api/usecases/qa/QaReputationRules.java` — **оставить на волну 6 (Q&A)**, здесь не трогать

**SSOT:** `reputation.md`

- [ ] **Step 1–4:** как Task 5; commit message `docs: add reputation-domain Javadoc wave`

---

### Task 7: Волна 5 — Verification

**Files:**
- `web/controller/VerificationController.java`
- Use cases: `create/verification/*`, `change/verification/*`, `get/verification/*`
- `services/verification/*`
- Domain: `Verification.java`, `VerificationFactory.java`
- Enums: `VerificationStatus.java`, `VerificationType.java`
- POI: `VerificationRepository*` (+ sql, mapper)
- `api/dto/verification/*`

**SSOT:** `verification.md`

- [ ] **Step 1–4:** как Task 5; commit message `docs: add verification-domain Javadoc wave`

---

### Task 8: Волна 6 — Q&A

**Files:**
- `web/controller/QaController.java`
- `web/dto/qa/**`
- `api/usecases/qa/**` (включая `QaReputationRules.java`, все impl)
- `api/usecases/services/qa/**`
- Domain: `Question.java`, `Answer.java`, `Vote.java`
- Enums: `QaVoteTarget.java`, `VoteType.java`
- POI: `QuestionRepository*`, `AnswerRepository*`, `VoteRepository*` (+ sql, `QaVoteSql`, mappers, `QaTagsHelper.java`)
- `api/dto/qa/*` если есть файлы

**SSOT:** `qa.md`, `reputation.md` (для правил очков в Q&A — только ссылка)

- [ ] **Step 1–4:** как Task 5; commit message `docs: add qa-domain Javadoc wave`

---

### Task 9: Волна 7 — Comments

**Files:**
- `web/controller/CommentController.java`
- `web/dto/comment/**`
- `api/usecases/comments/**`
- `api/usecases/services/comments/**`
- Domain: `Comment.java`, `CommentLike.java`
- Enum: `CommentEntityType.java`
- POI: `CommentRepository*`, `CommentLikeRepository*` (+ sql, mapper)
- `api/dto/comment/*`

**SSOT:** `comments.md`

- [ ] **Step 1–4:** как Task 5; commit message `docs: add comments-domain Javadoc wave`

---

### Task 10: Волна 8 — Остатки (config, OpenAPI, helpers, application)

**Files:**
- `OurAbroadApplication.java`
- `config/OpenApiConfig.java`
- `config/SpringdocCompatiblePathMatchConfiguration.java`
- `config/database/JdbcConfig.java`
- `config/database/TransactionConfig.java`
- `config/objectmapper/ObjectMapperConfiguration.java`
- `poi/storage/healthcheck/DbHealthCheck.java`
- `poi/storage/helper/ParamHelper.java`
- любые `src/main/java/**/*.java` без class-level `/**` после волн 0–7 (добить хвост)

**SSOT:** `layers.md`, `persistence.md` по смыслу

- [ ] **Step 1: Найти хвост без Javadoc**

```bash
find src/main/java -name '*.java' ! -name 'package-info.java' -print0 \
  | xargs -0 rg -L "/\*\*" 
```

Expected: список только файлов, которые ещё нужно покрыть; обработать каждый.

- [ ] **Step 2: Документировать Files + хвост** по стандарту (минимум class-level)
- [ ] **Step 3: Финальный verify**

```bash
find src/main/java -name '*.java' ! -name 'package-info.java' -print0 \
  | xargs -0 rg -L "/\*\*" 
```

Expected: **пустой вывод** (каждый production-класс имеет хотя бы class-level `/**`).

Плюс: все layer `package-info` на месте; выборочно 5 файлов из разных волн — без копипасты ErrorCode.

- [ ] **Step 4: Commit только по просьбе** — `docs: complete remaining Javadoc coverage`

---

## Self-review (plan vs spec)

| Spec requirement | Task |
|---|---|
| Standard + AGENTS pointer | Task 0 |
| Layer `package-info` | Task 1 |
| Wave 0 reference slice auth/login | Task 2 |
| Wave 1 identity remainder | Task 3 |
| Waves 2–7 domains | Tasks 4–9 |
| Wave 8 remainder | Task 10 |
| Russian; role+SSOT link; no ErrorCode copy | Global Constraints + templates |
| Tests out of scope | Global Constraints |
| DTO one-liner | Global Constraints + Task 0 doc |
| Commit only when asked | Every task Step Commit |

No TBD/placeholder steps remain. Wave tasks 4–9 reuse the same mechanical procedure with explicit file inventories and SSOT topic names (not «similar to Task N» without listing files).
