package com.irlix.presentation4.PayClient.mappers;

import com.irlix.presentation4.PayClient.dto.PayDto;
import com.irlix.presentation4.PayClient.model.Pay;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Create by dmitry on 01.08.2024
 *
 * @author : Dmitry Chernikov
 * @date : 01.08.2024
 * @project : PayClient
 * Iterface PayMapper
 */
@Mapper(componentModel = "spring")
public interface PayMapper {

    @Mapping(target = "recipientDto", source = "client")
    @Mapping(target = "clientDto", source = "client")
    PayDto toDto(Pay pay);

    @Mapping(target = "recipient", source = "recipientDto")
    @Mapping(target = "client", source = "clientDto")
    Pay toEntity(PayDto payDto);
}
