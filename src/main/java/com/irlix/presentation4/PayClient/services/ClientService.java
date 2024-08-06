package com.irlix.presentation4.PayClient.services;

import com.irlix.presentation4.PayClient.dto.ClientDto;
import com.irlix.presentation4.PayClient.mappers.ClientMapper;
import com.irlix.presentation4.PayClient.model.Pay;
import com.irlix.presentation4.PayClient.repositories.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Create by dmitry on 03.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 03.08.2024
 * @project : PayClient
 * Класс ClientService
 */
@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public ClientDto getById(UUID id) {
        return clientMapper.toDto(clientRepository.findById(id).orElse(null));
    }

    public List<ClientDto> getAll() {
        return clientRepository.findAll().stream().map(clientMapper::toDto).toList();
    }

    public ClientDto save(ClientDto clientDto) {
        return clientMapper.toDto(clientRepository.save(clientMapper.toEntity(clientDto)));
    }

    public void delete(UUID id) {
        clientRepository.deleteById(id);
    }

    public List<Pay> getAllInPays(UUID id) {
        return getById(id).getInPays();
    }

    public List<Pay> getAllOutPays(UUID id) {
        return getById(id).getOutPays();
    }
}
