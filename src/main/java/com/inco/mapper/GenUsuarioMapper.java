package com.inco.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Named;

import com.inco.dto.GenUsuarioDto;
import com.inco.model.GenUsuario;

@Mapper(componentModel = "spring")
public interface GenUsuarioMapper {

    // ✅ Métodos estándar para que MapStruct funcione con GenPerfilUsuarioMapper
    GenUsuarioDto toDto(GenUsuario usuario);
    GenUsuario toEntity(GenUsuarioDto dto);

    // ✅ Métodos personalizados solo para el servicio (no usados automáticamente)
    @Named("mapModel")
    GenUsuario mapModel(GenUsuarioDto usuario);

    @Named("mapModelConClave")
    GenUsuario mapModelConClave(GenUsuarioDto usuario);

    @Named("mapDto")
    GenUsuarioDto mapDto(GenUsuario usuario); // ← este ya NO será usado por MapStruct implícitamente

    List<GenUsuarioDto> toDtoList(List<GenUsuario> usuarios);
    List<GenUsuario> toEntityList(List<GenUsuarioDto> usuarios);
}
