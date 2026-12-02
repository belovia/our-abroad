package ru.belov.ourabroad.api.usecases.services.user;

import ru.belov.ourabroad.core.domain.Context;
import ru.belov.ourabroad.core.domain.User;

import java.util.Optional;

/**
 * Шаги над пользователем: поиск, сохранение и проверки уникальности через {@code UserRepository}.
 * Ошибки — через {@code Context}; см. openspec/docs/ssot/http-and-errors.md.
 * См. openspec/docs/ssot/identity.md и openspec/docs/ssot/persistence.md.
 */
public interface UserService {

    /** Находит пользователя по идентификатору; при отсутствии фиксирует ошибку в {@code Context}. */
    User findById(String userId, Context context);

    /** Находит пользователя по email; при отсутствии фиксирует ошибку в {@code Context}. */
    User findByEmail(String userEmail, Context context);

    /**
     * Поиск по email без записи кода ошибки в {@link Context} (сценарий логина).
     */
    Optional<User> findByEmailRaw(String email);

    /** Загружает пользователя по {@code userId}; {@code userPhone} не используется. При отсутствии фиксирует ошибку в {@code Context}. */
    User findByPhone(String userId, String userPhone, Context context);

    /** Сохраняет нового пользователя, если контекст без ошибки. */
    void save(User user, Context context);

    /** Сохраняет изменения пользователя, если контекст без ошибки. */
    void update(User user, Context context);

    /** Проверяет, занят ли email. */
    boolean existsByEmail(String userId, String email, Context context);

    /** Проверяет, занят ли телефон другим пользователем. */
    boolean existsByPhone(String excludeUserId, String phone, Context context);
}
