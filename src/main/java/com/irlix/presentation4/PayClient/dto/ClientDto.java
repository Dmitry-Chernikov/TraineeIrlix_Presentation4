package com.irlix.presentation4.PayClient.dto;

import com.irlix.presentation4.PayClient.model.Pay;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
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

    private BigDecimal balance; // баланс клиента

    private List<Pay> inPays; // входящие платежи клиента

    private List<Pay> outPays; // исходящие платежи клиента

}
