package com.inco.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Named;

import com.inco.dto.GenUsuarioDto;
import com.inco.model.GenUsuario;


@Mapper(componentModel = "spring")
public interface GenUsuarioMapper {
	@Named(value = "mapModel")
	GenUsuario MapModel (GenUsuarioDto usuario);
	
	GenUsuarioDto mapDto(GenUsuario Usuario);
	
	List<GenUsuarioDto> toListDto(List<GenUsuario> usuario);
	
	List<GenUsuario> toListModel(List<GenUsuarioDto> users);
	
	GenUsuario mapModelConClave (GenUsuarioDto usuario);
	
	
}
