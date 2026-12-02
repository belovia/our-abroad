package ru.belov.ourabroad.poi.storage;

import ru.belov.ourabroad.core.domain.RefreshToken;

import java.util.Optional;

/**
 * Хранение {@link RefreshToken}: сохранение, поиск по хэшу и удаление.
 * См. openspec/docs/ssot/persistence.md и openspec/docs/ssot/identity.md.
 */
public interface RefreshTokenRepository {

    /** Сохраняет запись refresh-токена. */
    void save(RefreshToken token);

    /** Ищет запись по хэшу токена. */
    Optional<RefreshToken> findByTokenHash(String tokenHash);

    /** Удаляет запись по идентификатору. */
    void deleteById(String id);

    /** Удаляет запись по хэшу токена. */
    void deleteByTokenHash(String tokenHash);

    /** Удаляет все записи пользователя. */
    void deleteAllByUserId(String userId);
}
