package com.inco.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inco.model.GenUsuario;

@Repository
public interface UsuarioRepository extends JpaRepository<GenUsuario, Integer> {
    Optional<GenUsuario> findByUsuarioLogin(String usuarioLogin);
}