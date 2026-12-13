package ru.mirea.aquarium.backend.auth.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class AuthResponse {

    private final String accessToken;
    private final String tokenType;
}