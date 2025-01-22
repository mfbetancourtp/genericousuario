package com.inco.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inco.model.GenUsuario;

public interface UsersGenericoRepository extends JpaRepository<GenUsuario, Long>{
	
	

}
