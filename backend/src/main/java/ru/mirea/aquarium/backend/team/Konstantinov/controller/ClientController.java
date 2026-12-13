package ru.mirea.aquarium.backend.team.Konstantinov.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import ru.mirea.aquarium.backend.team.Konstantinov.domain.ClientStatus;
import ru.mirea.aquarium.backend.team.Konstantinov.dto.ClientCreateRequestDTO;
import ru.mirea.aquarium.backend.team.Konstantinov.dto.ClientResponseDTO;
import ru.mirea.aquarium.backend.team.Konstantinov.dto.ClientUpdateRequestDTO;
import ru.mirea.aquarium.backend.team.Konstantinov.service.ClientService;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.UUID;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/clients")
@AllArgsConstructor
public class ClientController {
    private final ClientService service;

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public List<ClientResponseDTO> getAllClients(
            @RequestParam(required = false, name="name") String fullName,
            @RequestParam(required = false, name="phone") String phone,
            @RequestParam(required = false, name="gmail") String gmail,
            @RequestParam(required = false) ClientStatus status) {
        return service.getAllClients(fullName, phone, gmail, status).stream().map(ClientResponseDTO::from).toList();
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ClientResponseDTO getClientById(@PathVariable UUID id) {
        return ClientResponseDTO.from(service.getClientById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('EDITOR', 'ADMIN')")
    public ClientResponseDTO create(@Valid @RequestBody ClientCreateRequestDTO request) {
        return ClientResponseDTO.from(service.createClient(request));
    }

    @PutMapping
    @PreAuthorize("hasAnyRole('EDITOR', 'ADMIN')")
    public ClientResponseDTO update(@Valid @RequestBody ClientUpdateRequestDTO request) {
        return ClientResponseDTO.from(service.updateClient(request));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('EDITOR', 'ADMIN')")
    public ClientResponseDTO active(@PathVariable UUID id, @RequestParam ClientStatus status) {
        return ClientResponseDTO.from(service.changeStatus(id, status));
    }
}