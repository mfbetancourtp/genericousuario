package com.inco.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.inco.model.GenUsuario;

@Repository
public interface GenUsuarioRepository extends JpaRepository<GenUsuario, Integer> {
    GenUsuario findByUsuarioLogin(String usuarioLogin);
    
	@Query("SELECT u FROM GenUsuario u JOIN FETCH u.cliente")
	Page<GenUsuario> findAllWithCliente(Pageable pageable);
}