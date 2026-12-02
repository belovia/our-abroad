package ru.belov.ourabroad.web.validators;

/**
 * Коды исхода сценария и клиентские сообщения; фиксируются в {@code Context}.
 * Список кодов и тексты — в openspec/docs/ssot/http-and-errors.md; здесь не дублируются.
 */
public enum ErrorCode {

    SUCCESS("Успешно"),

    // Общие ошибки
    FIELD_REQUIRED("Поле обязательно для заполнения"),

    // Email ошибки
    EMAIL_REQUIRED("Email обязателен"),
    USER_ID_REQUIRED("userId обязателен"),
    USER_NOT_FOUND("Пользователь не найден"),
    SPECIALIST_SERVICE_NOT_FOUND("Услуга не найдена"),
    SPECIALIST_PROFILE_NOT_FOUND("Специалист не найден"),
    EMAIL_INVALID_FORMAT("Email имеет неверный формат. Пример: user@example.com"),
    EMAIL_ALREADY_EXISTS("Пользователь с таким email уже существует"),
    USER_ALREADY_EXISTS("Пользователь с таким id уже существует"),
    SPECIALIST_ALREADY_EXISTS("Специалист с таким id уже существует"),
    VALIDATION_ERROR("Ошибка валидации поля"),
    DB_ERROR("Проблема при работе БД"),
    REQUEST_VALIDATION_ERROR("Ошибка валидации запроса"),

    // Телефон ошибки
    PHONE_INVALID_FORMAT("Телефон должен быть в формате +79123456789 (10-15 цифр после +)"),
    PHONE_ALREADY_EXISTS("Пользователь с таким телефоном уже существует"),
    TELEGRAM_INVALID("Ошибка валидации Telegram-аккаунта"),
    WHATSAPP_INVALID("Ошибка валидации WhatsApp-аккаунта"),
    PRICE_MUST_BE_BIGGER_THAN_ZERO("Должно быть больше нуля"),


    // Пароль ошибки
    PASSWORD_REQUIRED("Пароль обязателен"),
    PASSWORD_LENGTH_INVALID("Пароль должен быть от 8 до 16 символов"),
    PASSWORD_UPPERCASE_REQUIRED("Пароль должен содержать хотя бы одну заглавную букву"),
    PASSWORD_DIGIT_REQUIRED("Пароль должен содержать хотя бы одну цифру"),
    PASSWORD_INVALID_CHARACTERS("Разрешены только латинские буквы, цифры и специальные символы @$!%*?&"),
    PASSWORD_WEAK("Пароль не соответствует требованиям безопасности"),
    PASSWORDS_ARE_NOT_EQUAL("Старый пароль не соответствует введённому"),

    // Имя/отображение профиля
    DISPLAY_NAME_TOO_SHORT("Имя для отображения должно содержать минимум 2 символа"),
    DISPLAY_NAME_TOO_LONG("Имя для отображения должно содержать максимум 50 символов"),

    // Профиль
    BIO_TOO_LONG("Описание не должно превышать 500 символов"),
    PROFILE_NOT_FOUND("Профиль не найден"),

    // Специалист
    CATEGORY_REQUIRED("Категория специалиста обязательна"),
    PRICE_RANGE_INVALID("Минимальная цена не может быть больше максимальной"),

    // Репутация
    REPUTATION_NOT_FOUND("Репутация не найдена"),
    REPUTATION_ALREADY_EXISTS("Репутация для пользователя уже существует"),
    REPUTATION_POINTS_INVALID("Количество очков должно быть больше нуля"),

    // Верификация
    VERIFICATION_TYPE_INVALID("Неверный тип верификации"),
    VERIFICATION_ALREADY_EXISTS("Верификация уже существует"),
    VERIFICATION_NOT_FOUND("Верификация не найдена"),
    VERIFICATION_NOT_PENDING("Верификация не ожидает подтверждения"),

    // Q&A
    QUESTION_NOT_FOUND("Вопрос не найден"),
    ANSWER_NOT_FOUND("Ответ не найден"),
    PERMISSION_DENIED("Недостаточно прав"),
    VOTE_UPDATE_FAILED("Не удалось сохранить голос"),
    ENTITY_VOTE_UPDATE_FAILED("Не удалось обновить счётчик голосов"),

    // Комментарии
    COMMENT_NOT_FOUND("Комментарий не найден"),
    COMMENT_NESTING_TOO_DEEP("Превышена глубина вложенности комментариев"),

    // Запись к специалисту (booking)
    BOOKING_NOT_FOUND("Запись не найдена"),
    REVIEW_SCORE_INVALID("Оценка должна быть от 1 до 5"),
    REVIEW_NOT_ALLOWED("Отзыв можно оставить только после подтверждённого визита"),
    REVIEW_ALREADY_EXISTS("Отзыв по этой записи уже оставлен"),
    SPECIALIST_NOT_FOUND("Специалист не найден"),
    SERVICE_NOT_AVAILABLE("Услуга недоступна"),
    ACCESS_DENIED("Доступ запрещён"),
    INVALID_BOOKING_STATE("Недопустимое состояние записи"),

    // Аутентификация / JWT
    UNAUTHORIZED("Требуется авторизация"),
    INVALID_CREDENTIALS("Неверный email или пароль"),
    USER_BLOCKED("Учётная запись заблокирована"),
    TOKEN_EXPIRED("Срок действия токена истёк"),
    TOKEN_INVALID("Недействительный токен"),
    REFRESH_TOKEN_INVALID("Недействительный refresh-токен"),
    REFRESH_TOKEN_REUSED("Refresh-токен уже использован или отозван");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    /** Текст сообщения для ответа API. */
    public String getMessage() {
        return message;
    }

    /** Текст сообщения с подстановкой аргументов через {@link String#format}. */
    public String getMessage(Object... args) {
        return String.format(message, args);
    }

    // Можно добавить коды ошибок для клиента
    /** Машинное имя кода (имя константы в нижнем регистре). */
    public String getCode() {
        return name().toLowerCase();
    }
}
