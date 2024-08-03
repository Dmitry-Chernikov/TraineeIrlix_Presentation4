package com.irlix.presentation4.PayClient.controllers;

import com.irlix.presentation4.PayClient.services.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
