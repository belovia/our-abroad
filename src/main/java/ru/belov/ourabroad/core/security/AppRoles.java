package ru.belov.ourabroad.core.security;

/**
 * Константы ролей приложения и роль по умолчанию.
 * См. openspec/docs/ssot/identity.md и openspec/docs/ssot/layers.md.
 */
public final class AppRoles {

    public static final String USER = "ROLE_USER";
    public static final String ADMIN = "ROLE_ADMIN";

    public static final String DEFAULT = USER;

    private AppRoles() {
    }
}
