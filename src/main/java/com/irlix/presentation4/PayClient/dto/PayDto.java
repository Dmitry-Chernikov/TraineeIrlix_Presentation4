package com.irlix.presentation4.PayClient.dto;

import lombok.Getter;
import lombok.Setter;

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


    private double sum; //Сумма платежа


    private String recipient; //Получатель платежа


    private String description; //Описание платежа


    private String nameRecipients; //Клиент платежа


    private String nameClient; //Клиент платежа
}
