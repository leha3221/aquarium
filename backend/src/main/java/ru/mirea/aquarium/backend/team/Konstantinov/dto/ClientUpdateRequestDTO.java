package ru.mirea.aquarium.backend.team.Konstantinov.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.mirea.aquarium.backend.team.Konstantinov.domain.ClientStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientUpdateRequestDTO {
    @NotNull(message = "id обязателен")
    private UUID id;

    @NotBlank(message = "ФИО не может быть пустым")
    @Size(max = 120, message = "ФИО должно содержать не более 120 символов")
    private String fullName;

    @NotBlank(message = "Телефон не может быть пустым")
    @Size(max = 30, message = "Телефон должен содержать не более 30 символов")
    private String phone;

    @Email(message = "Некорректный email")
    @Size(max = 160, message = "Email должен содержать не более 160 символов")
    private String email;

    @Size(max = 255, message = "Адрес должен содержать не более 255 символов")
    private String address;

    @NotNull(message = "Статус обязателен")
    private ClientStatus status;
}
