package com.inco.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.inco.dto.GenUsuarioDto;
import com.inco.model.GenUsuario;

@Mapper
public interface UsersGenericoMapper {
	
	
	GenUsuario mapModelGen(GenUsuarioDto user);
	
	GenUsuarioDto MapModel(GenUsuario user);

}
