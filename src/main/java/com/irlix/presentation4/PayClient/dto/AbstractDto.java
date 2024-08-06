package com.irlix.presentation4.PayClient.dto;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.UUID;

/**
 * Create by dmitry on 01.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 01.08.2024
 * @project : PayClient
 * Класс AbstractDto
 */
@Getter
@Setter
public class AbstractDto implements Serializable {
    private UUID id;
}
/*DTO (Data Transfer Object) - это объект, который используется
для передачи данных между различными частями приложения.
Он не содержит логики и не взаимодействует с базой данных.*/
