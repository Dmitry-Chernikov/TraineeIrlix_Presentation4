package com.irlix.presentation4.PayClient.services;

import com.irlix.presentation4.PayClient.dto.PayDto;
import com.irlix.presentation4.PayClient.mappers.PayMapper;
import com.irlix.presentation4.PayClient.repositories.PayRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Create by dmitry on 03.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 03.08.2024
 * @project : PayClient
 * Класс PayService
 */
@Service
@RequiredArgsConstructor
public class PayService {
    private final ClientService clientService;
    private final PayRepository payRepository;
    private final PayMapper payMapper;

    public PayDto getById(UUID id) {
        return payMapper.toDto(payRepository.findById(id).orElse(null));
    }

    public List<PayDto> getAll() {
        return payRepository.findAll().stream().map(payMapper::toDto).toList();
    }

    @Transactional
    public PayDto save(PayDto payDto) {
        clientService.getById(payMapper.toEntity(payDto).getClient().getId()).setBalance(
                clientService.getById(payMapper.toEntity(payDto).getClient().getId()).getBalance().subtract(payDto.getSum()));

        clientService.getById(payMapper.toEntity(payDto).getRecipient().getId()).setBalance(
                clientService.getById(payMapper.toEntity(payDto).getRecipient().getId()).getBalance().subtract(payDto.getSum()));

        return payMapper.toDto(payRepository.save(payMapper.toEntity(payDto)));
    }

    public void delete(UUID id) {
        payRepository.deleteById(id);
    }

}
