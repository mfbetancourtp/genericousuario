package com.inco.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inco.model.GenUsuario;

@Repository
public interface GenUsuarioRepository extends JpaRepository<GenUsuario, Integer> {
    GenUsuario findByUsuarioLogin(String usuarioLogin);
}