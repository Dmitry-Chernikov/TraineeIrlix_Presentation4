package com.irlix.presentation4.PayClient.mappers;

import com.irlix.presentation4.PayClient.dto.ClientDto;
import com.irlix.presentation4.PayClient.model.Client;
import org.mapstruct.Mapper;

/**
 * Create by dmitry on 01.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 01.08.2024
 * @project : PayClient
 * Iterface ClientMapper
 */
@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientDto toDto(Client  client);
    Client  toEntity(ClientDto clientDto);
}
