package com.irlix.presentation4.PayClient.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Create by dmitry on 01.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 01.08.2024
 * @project : PayClient
 * Класс PayDto
 */
@Getter
@Setter
public class PayDto extends AbstractDto {

    private LocalDate date; //Дата платежа

    private BigDecimal sum; //Сумма платежа

    private ClientDto recipientDto; //Получатель платежа

    private String description; //Описание платежа

    private ClientDto clientDto; //Клиент платежа
}
