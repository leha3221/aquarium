package ru.mirea.aquarium.backend.team.Konstantinov.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mirea.aquarium.backend.team.Konstantinov.domain.Client;
import ru.mirea.aquarium.backend.team.Konstantinov.domain.ClientStatus;
import ru.mirea.aquarium.backend.team.Konstantinov.dto.ClientCreateRequestDTO;
import ru.mirea.aquarium.backend.team.Konstantinov.dto.ClientUpdateRequestDTO;
import ru.mirea.aquarium.backend.team.Konstantinov.repository.ClientRepository;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ClientService {
    private final ClientRepository repo;

    @Transactional(readOnly = true)
    public List<Client> getAllClients(String fullName, String phone, String gmail, ClientStatus status) {
        Specification<Client> spec = (root, query, cb) -> cb.conjunction();
        if (fullName != null && !fullName.isBlank()) {
            String pattern = "%" + fullName.trim().toLowerCase(Locale.ROOT) + "%";
            spec = spec.and((root, query, cb) -> cb.or(
                    cb.like(cb.lower(root.get("fullName")), pattern)));
        }
        if (phone != null && !phone.isBlank()) {
            String pattern = "%" + phone.trim().toLowerCase(Locale.ROOT) + "%";
            spec = spec.and((root, query, cb) -> cb.or(
                    cb.like(cb.lower(root.get("phone")), pattern)));
        }
        if (gmail != null && !gmail.isBlank()) {
            String pattern = "%" + gmail.trim().toLowerCase(Locale.ROOT) + "%";
            spec = spec.and((root, query, cb) -> cb.or(
                    cb.like(cb.lower(root.get("gmail")), pattern)));
        }

        if (status != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("status"), status));
        }

        return repo.findAll(spec, Sort.by(Sort.Direction.ASC, "fullName"));
    }

    @Transactional(readOnly = true)
    public Client getClientById(UUID id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Клиент с id " + id + " не найден"));
    }

    @Transactional
    public Client createClient(ClientCreateRequestDTO dto) {
        Client client = new Client();
        applyFields(client, dto.getFullName(), dto.getPhone(), dto.getEmail(), dto.getAddress());
        return repo.save(client);
    }

    @Transactional
    public Client updateClient(ClientUpdateRequestDTO dto) {
        Client client = getClientById(dto.getId());
        applyFields(client, dto.getFullName(), dto.getPhone(), dto.getEmail(), dto.getAddress());
        client.setStatus(dto.getStatus());
        return repo.save(client);
    }

    @Transactional
    public Client changeStatus(UUID id, ClientStatus status) {
        Client client = getClientById(id);
        client.setStatus(status);
        return repo.save(client);
    }

    private void applyFields(Client client, String fullName, String phone, String email, String address) {
        client.setFullName(fullName.trim());
        client.setPhone(phone.trim());
        client.setEmail(blankToNull(email));
        client.setAddress(blankToNull(address));
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
