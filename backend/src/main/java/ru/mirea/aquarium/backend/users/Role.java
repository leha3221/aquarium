package ru.mirea.aquarium.backend.users;

public enum Role {
    VIEWER,
    EDITOR,
    ADMIN;

    public String getAuthority() {
        return "ROLE_" + name();
    }
}
