package com.inco.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.inco.dto.GenPerfilUsuarioDto;
import com.inco.model.GenPerfilUsuario;

@Mapper(componentModel = "spring", uses = {
	    GenPerfilMapper.class,
	    GenUsuarioMapper.class,
	    GenAplicacionMapper.class
	})
	public interface GenPerfilUsuarioMapper {

	    @Mapping(source = "perfil", target = "idPerfil")
	    @Mapping(source = "usuario", target = "idUsuario")
	    @Mapping(source = "aplicacion", target = "idAplicacion")
	    GenPerfilUsuarioDto toDto(GenPerfilUsuario entity);

	    @Mapping(source = "idPerfil", target = "perfil")
	    @Mapping(source = "idUsuario", target = "usuario")
	    @Mapping(source = "idAplicacion", target = "aplicacion")
	    GenPerfilUsuario toEntity(GenPerfilUsuarioDto dto);

	    List<GenPerfilUsuarioDto> toDtoList(List<GenPerfilUsuario> entities);
	}
