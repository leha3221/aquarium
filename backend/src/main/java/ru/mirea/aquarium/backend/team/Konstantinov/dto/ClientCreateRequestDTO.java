package ru.mirea.aquarium.backend.team.Konstantinov.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientCreateRequestDTO {
        @NotBlank @Size(max = 120)
        private String fullName;

        @NotBlank @Size(max = 30)
        private String phone;

        @Email @Size(max = 160)
        private String email;

        @Size(max = 255)
        private String address;
}
