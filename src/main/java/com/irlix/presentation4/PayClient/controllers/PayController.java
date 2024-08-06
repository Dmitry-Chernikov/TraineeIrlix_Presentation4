package com.irlix.presentation4.PayClient.controllers;

import com.irlix.presentation4.PayClient.Exceptions.CustomExceptionHandler;
import com.irlix.presentation4.PayClient.dto.PayDto;
import com.irlix.presentation4.PayClient.services.PayService;
import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Create by dmitry on 03.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 03.08.2024
 * @project : PayClient
 * Класс PayController
 */
@RestController
@RequestMapping(value = {"/"})
@RequiredArgsConstructor
@CustomExceptionHandler
public class PayController {
    private final PayService payService;

    @GetMapping(path = "/pays")
    public List<PayDto> getAllPays() {
        return payService.getAll();
    }

    @GetMapping(path = "/pays/{id}")
    public ResponseEntity<PayDto> getPayById(@PathVariable("id") UUID id) throws ServiceException {
        try {
            return Optional.ofNullable(payService.getById(id)).map(dto -> new ResponseEntity<>(dto, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(null, HttpStatus.NOT_FOUND));
        } catch (ServiceException e) {
            throw new ServiceException(e.toString());
        }finally {
            return new ResponseEntity<>(null, HttpStatus.OK);
        }

    }

    @PostMapping(path = "/pays")
    public PayDto createPay(@RequestBody PayDto payDto) {
        return payService.save(payDto);
    }

    @PutMapping(path = "/pays/{id}")
    public PayDto updatePay(@RequestBody PayDto payDto) {
        return payService.save(payDto);
    }

    @DeleteMapping(path = "/pays/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void deletePay(@PathVariable("id") UUID id) {
        payService.delete(id);
    }
}
