package com.inco.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.inco.dto.GenUsuarioDto;
import com.inco.model.GenUsuario;


@Mapper(componentModel = "spring")
public interface GenUsuarioMapper {
    GenUsuarioMapper INSTANCE = Mappers.getMapper(GenUsuarioMapper.class);

    @Mapping(source = "cliente.id", target = "clienteId")
    GenUsuarioDto toDto(GenUsuario entity);

    @Mapping(source = "clienteId", target = "cliente.id")
    GenUsuario toEntity(GenUsuarioDto dto);

    List<GenUsuarioDto> toDtoList(List<GenUsuario> entities);
    List<GenUsuario> toEntityList(List<GenUsuarioDto> dtos);
    
    
}
