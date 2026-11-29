package ru.mirea.aquarium.backend.team.Konstantinov.dto;

import ru.mirea.aquarium.backend.team.Konstantinov.domain.Client;
import java.time.Instant;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.mirea.aquarium.backend.team.Konstantinov.domain.ClientStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClientResponseDTO {
    private UUID id;
    private String fullName;
    private String phone;
    private String email;
    private String address;
    private ClientStatus status;
    private Instant createdAt;
    private Instant updatedAt;

    public static ClientResponseDTO from(Client client) {
        ClientResponseDTO clientResponseDTO = new ClientResponseDTO();
        clientResponseDTO.setId(client.getId());
        clientResponseDTO.setFullName(client.getFullName());
        clientResponseDTO.setPhone(client.getPhone());
        clientResponseDTO.setEmail(client.getEmail());
        clientResponseDTO.setAddress(client.getAddress());
        clientResponseDTO.setStatus(client.getStatus());
        clientResponseDTO.setCreatedAt(client.getCreatedAt());
        clientResponseDTO.setUpdatedAt(client.getUpdatedAt());
        return clientResponseDTO;
    }
}



