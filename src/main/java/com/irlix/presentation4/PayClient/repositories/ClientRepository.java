package com.irlix.presentation4.PayClient.repositories;

import com.irlix.presentation4.PayClient.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * Create by dmitry on 03.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 03.08.2024
 * @project : PayClient
 * Iterface ClientRepository
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, UUID> {
}
