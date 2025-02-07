package com.inco.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.inco.dto.GenPerfilUsuarioDto;
import com.inco.model.GenPerfilUsuario;

@Mapper(componentModel = "spring", uses = {GenPerfilMapper.class, GenUsuarioMapper.class, GenAplicacionMapper.class})
public interface GenPerfilUsuarioMapper {

	  @Mapping(source = "perfil.id", target = "idPerfil.id")
	    @Mapping(source = "usuario.id", target = "idUsuario.id")
	    @Mapping(source = "aplicacion.id", target = "idAplicacion.id")
	    GenPerfilUsuarioDto toDto(GenPerfilUsuario entity); // Método individual

	    @Mapping(source = "idPerfil.id", target = "perfil.id")
	    @Mapping(source = "idUsuario.id", target = "usuario.id")
	    @Mapping(source = "idAplicacion.id", target = "aplicacion.id")
	    GenPerfilUsuario toEntity(GenPerfilUsuarioDto dto);

	    List<GenPerfilUsuarioDto> toDtoList(List<GenPerfilUsuario> entities);
}