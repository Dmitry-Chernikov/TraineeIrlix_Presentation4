package com.irlix.presentation4.PayClient.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * Create by dmitry on 01.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 01.08.2024
 * @project : PayClient
 * Класс Pay
 */
@Entity(name = "Pay")
@Getter
@Setter
public class Pay extends BaseEntity{

    @Column(name = "date")
    private Date date; //Дата платежа

    @Column(name = "sum")
    private double sum; //Сумма платежа

    @Column(name = "recipient")
    private String recipient; //Получатель платежа

    @Column(name = "description")
    private String description; //Описание платежа

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client; //Клиент платежа

}

