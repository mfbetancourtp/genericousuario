package com.inco.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.inco.dto.GenPerfilUsuarioDto;
import com.inco.model.GenPerfilUsuario;

@Mapper(componentModel = "spring", uses = {GenPerfilMapper.class, GenUsuarioMapper.class, GenAplicacionMapper.class})
public interface GenPerfilUsuarioMapper {

    @Mapping(source = "perfil.id", target = "idPerfil")
    @Mapping(source = "usuario.id", target = "idUsuario")
    @Mapping(source = "aplicacion.id", target = "idAplicacion")
    GenPerfilUsuarioDto toDto(GenPerfilUsuario entity);

    @Mapping(source = "idPerfil", target = "perfil.id")
    @Mapping(source = "idUsuario", target = "usuario.id")
    @Mapping(source = "idAplicacion", target = "aplicacion.id")
    GenPerfilUsuario toEntity(GenPerfilUsuarioDto dto);

    // Métodos añadidos para listas
    List<GenPerfilUsuarioDto> toDtoList(List<GenPerfilUsuario> entities);
    List<GenPerfilUsuario> toEntityList(List<GenPerfilUsuarioDto> dtos);
}