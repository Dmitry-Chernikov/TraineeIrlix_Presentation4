package com.irlix.presentation4.PayClient.controllers;

import com.irlix.presentation4.PayClient.dto.ClientDto;
import com.irlix.presentation4.PayClient.model.Pay;
import com.irlix.presentation4.PayClient.services.ClientService;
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
 * Класс ClientController
 */
@RestController
@RequestMapping(value = {"/"})
@RequiredArgsConstructor
public class ClientController {
    private final ClientService clientService;

    @GetMapping(path = "/clients")
    public List<ClientDto> getAllClients() {
        return clientService.getAll();
    }

    @GetMapping(path = "/clients/{id}/in/pays")
    public List<Pay> getAllInPays(@PathVariable("id") UUID id) {
        return clientService.getAllInPays(id);
    }

    @GetMapping(path = "/clients/{id}/out/pays")
    public List<Pay> getAllOutPays(@PathVariable("id") UUID id) {
        return clientService.getAllOutPays(id);
    }

    @GetMapping(path = "/clients/{id}")
    public ResponseEntity<ClientDto> getClientById(@PathVariable("id") UUID id) throws ServiceException {
        try {
            return Optional.ofNullable(clientService.getById(id)).map(dto -> new ResponseEntity<>(dto, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(null, HttpStatus.NOT_FOUND));
        } catch (ServiceException e) {
            throw new ServiceException(e.toString());
        }finally {
            return new ResponseEntity<>(null, HttpStatus.OK);
        }

    }

    @PostMapping(path = "/clients")
    public ClientDto createClient(@RequestBody ClientDto clientDto) {
        return clientService.save(clientDto);
    }

    @PutMapping(path = "/clients/{id}")
    public ClientDto updateClient(@RequestBody ClientDto clientDto) {
        return clientService.save(clientDto);
    }

    @DeleteMapping(path = "/clients/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void deleteClient(@PathVariable("id") UUID id) {
        clientService.delete(id);
    }
}
