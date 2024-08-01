package com.irlix.presentation4.PayClient.mappers;

import com.irlix.presentation4.PayClient.dto.PayDto;
import com.irlix.presentation4.PayClient.model.Pay;
import org.mapstruct.Mapper;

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
    PayDto toDto(PayDto payDto);
    Pay toEntity(PayDto payDto);
}
