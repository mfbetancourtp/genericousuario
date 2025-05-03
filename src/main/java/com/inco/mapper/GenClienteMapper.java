package com.inco.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.inco.dto.GenClienteDto;
import com.inco.model.GenCliente;

@Mapper(componentModel = "spring", uses = {Entid4114Mapper.class})
public interface GenClienteMapper {

    GenClienteDto toDto(GenCliente genCliente);

    GenCliente toEntity(GenClienteDto genClienteDto);
//prueba 
    List<GenClienteDto> toDtoList(List<GenCliente> genClientes);

    List<GenCliente> toEntityList(List<GenClienteDto> genClienteDtos);
}