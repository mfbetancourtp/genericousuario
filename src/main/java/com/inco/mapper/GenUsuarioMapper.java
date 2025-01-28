package com.inco.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.inco.dto.GenUsuarioDto;
import com.inco.model.GenUsuario;

@Mapper(componentModel = "spring", uses = {GenClienteMapper.class})
public interface GenUsuarioMapper {

    @Mapping(source = "clienteId", target = "cliente.id")
    GenUsuario toEntity(GenUsuarioDto dto);

    @Mapping(source = "cliente.id", target = "clienteId")
    GenUsuarioDto toDto(GenUsuario entity);

    List<GenUsuarioDto> toDtoList(List<GenUsuario> entities);
}