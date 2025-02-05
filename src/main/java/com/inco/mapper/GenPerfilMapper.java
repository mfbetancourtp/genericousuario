package com.inco.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.inco.dto.GenPerfilDto;
import com.inco.model.GenPerfil;

@Mapper(componentModel = "spring")
public interface GenPerfilMapper {
    GenPerfilMapper INSTANCE = Mappers.getMapper(GenPerfilMapper.class);

    GenPerfilDto toDto(GenPerfil entity);
    GenPerfil toEntity(GenPerfilDto dto);

    List<GenPerfilDto> toDtoList(List<GenPerfil> entities);
    List<GenPerfil> toEntityList(List<GenPerfilDto> dtos);
}