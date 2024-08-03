package com.irlix.presentation4.PayClient.services;

import com.irlix.presentation4.PayClient.dto.PayDto;
import com.irlix.presentation4.PayClient.mappers.PayMapper;
import com.irlix.presentation4.PayClient.repositories.PayRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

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
    private final PayRepository payRepository;
    private final PayMapper payMapper;

    public PayDto getById(Long id) {
        return payMapper.toDto(payRepository.findById(id).orElse(null));
    }

    public List<PayDto> getAll() {
        return payRepository.findAll().stream().map(payMapper::toDto).toList();
    }

    public PayDto save(PayDto payDto) {
        return payMapper.toDto(payRepository.save(payMapper.toEntity(payDto)));
    }

    public void delete(Long id) {
        payRepository.deleteById(id);
    }
}
