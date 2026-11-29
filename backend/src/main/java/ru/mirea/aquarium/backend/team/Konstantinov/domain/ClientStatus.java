package ru.mirea.aquarium.backend.team.Konstantinov.domain;

public enum ClientStatus {
    ACTIVE("Активный"),
    INACTIVE("Неактивный");

    private final String title;

    ClientStatus(String title) {
        this.title = title;
    }

    private String GetTitle() {
        return title;
    }

}
