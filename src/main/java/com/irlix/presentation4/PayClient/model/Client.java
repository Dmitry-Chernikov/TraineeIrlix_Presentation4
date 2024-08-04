package com.irlix.presentation4.PayClient.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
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
 * Класс Client
 */
@Entity(name = "client")
@Getter
@Setter
public class Client extends BaseEntity{

    @Column(name = "name")
    private String name; // имя клиента

    @Column(name = "phone")
    private String phone; // номер телефона клиента

    @Column(name = "balance")
    private double balance; // баланс клиента

    @OneToMany(mappedBy = "recipient", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pay> inPays = new ArrayList<>(); // входящие платежи клиента

    @OneToMany(mappedBy = "client", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pay> outPays = new ArrayList<>(); // исходящие платежи клиента
}

//CascadeType.ALL указывает, что все операции, связанные с сущностью (например, сохранение, обновление или удаление),
// должны автоматически выполняться для всех связанных сущностей.

//orphanRemoval = true указывает, что если у родительской сущности есть связанные дочерние сущности, которые больше
// не связаны с родительской сущностью, они должны быть удалены.

//fetch определяет тип загрузки родительской сущности, FetchType.LAZY при загрузке родительской сущности, дочерняя сущность загружена не будет, вместо нее будет создан proxy-объекта.
// FetchType.EAGER при загрузке родительской сущности, дочерняя сущность будет загружена автоматически.