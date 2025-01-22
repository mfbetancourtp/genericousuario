package com.inco.service;

import java.util.Optional;

import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.inco.dto.GenUsuarioDto;
import com.inco.mapper.UsersGenericoMapper;
import com.inco.model.GenUsuario;
import com.inco.repository.UsersGenericoRepository;

@Service
public class UsersGenericoService {
	
	@Autowired
	private UsersGenericoRepository usersGenericoRepository;
	
	private UsersGenericoMapper usuGenericoMapper;
	
	
	public GenUsuarioDto CrreateUsers (GenUsuarioDto user) {
		GenUsuario newUsers =  usuGenericoMapper.mapModelGen(user);
		return usuGenericoMapper.MapModel(usersGenericoRepository.save(newUsers));
		
	}
		

}
