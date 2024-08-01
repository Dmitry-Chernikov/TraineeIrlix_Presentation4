package com.irlix.presentation4.PayClient.mappers;

import com.irlix.presentation4.PayClient.dto.ClientDto;
import com.irlix.presentation4.PayClient.model.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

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

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "pays", ignore = true)
    Client  toEntity(ClientDto clientDto);
    List<Client> toEntityList(List<ClientDto> clientDtoListList);
}
