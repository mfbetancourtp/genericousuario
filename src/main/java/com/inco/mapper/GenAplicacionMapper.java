package com.inco.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.inco.dto.GenAplicacionDto;
import com.inco.model.GenAplicacion;

@Mapper(componentModel = "spring")
public interface GenAplicacionMapper {
    GenAplicacionMapper INSTANCE = Mappers.getMapper(GenAplicacionMapper.class);

    GenAplicacionDto toDto(GenAplicacion entity);
    GenAplicacion toEntity(GenAplicacionDto dto);

    List<GenAplicacionDto> toDtoList(List<GenAplicacion> entities);
    List<GenAplicacion> toEntityList(List<GenAplicacionDto> dtos);
}
