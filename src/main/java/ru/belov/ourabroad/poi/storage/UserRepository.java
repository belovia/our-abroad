package ru.belov.ourabroad.poi.storage;

import ru.belov.ourabroad.core.domain.User;
import ru.belov.ourabroad.core.enums.UserStatus;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Хранение {@link User}: поиск, сохранение, смена статуса и last login.
 * См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/identity.md.
 */
public interface UserRepository {

    /** Ищет пользователя по идентификатору. */
    Optional<User> findById(String id);

    /** Ищет пользователя по email. */
    Optional<User> findByEmail(String email);

    /** Сохраняет пользователя (создание или обновление). */
    void save(User user);

    /** Обновляет время последнего входа; {@code true}, если строка найдена и изменена. */
    boolean updateLastLogin(String userId, LocalDateTime lastLoginAt);

    /** Обновляет статус пользователя; {@code true}, если строка найдена и изменена. */
    boolean updateStatus(String userId, UserStatus status);

    /** Проверяет, занят ли email. */
    boolean existsByEmail(String userId, String email);

    /** Проверяет, занят ли телефон другим пользователем (исключая {@code excludeUserId}). */
    boolean existsByPhone(String excludeUserId, String phone);
}
