package com.irlix.presentation4.PayClient.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Create by dmitry on 01.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 01.08.2024
 * @project : PayClient
 * Класс Pay
 */
@Entity(name = "pay")
@Getter
@Setter
public class Pay extends BaseEntity{

    @DateTimeFormat(pattern="yyyy-MM-dd hh:mm:ss")
    @Column(name = "date")
    @Temporal(TemporalType.DATE)
    private LocalDate date; //Дата платежа

    @Column(name = "sum")
    private BigDecimal sum; //Сумма платежа

    @ManyToOne
    @JoinColumn(name = "recipient_id")
    private Client recipient; //Получатели платежа

    @Column(name = "description")
    private String description; //Описание платежа

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client; //Клиент платежа

}

