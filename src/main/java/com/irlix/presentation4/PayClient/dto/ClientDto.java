package com.irlix.presentation4.PayClient.dto;

import com.irlix.presentation4.PayClient.model.Pay;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Create by dmitry on 01.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 01.08.2024
 * @project : PayClient
 * Класс ClientDto
 */
@Getter
@Setter
public class ClientDto extends  AbstractDto{

    private String name; // имя клиента


    private String phone; // номер телефона клиента


    private float balance; // баланс клиента

    private List<Pay> inPays= new ArrayList<>(); // входящие платежи клиента

    private List<Pay> outPays= new ArrayList<>(); // исходящие платежи клиента

}
