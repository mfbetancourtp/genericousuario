package com.inco.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inco.model.GenPerfilUsuario;
import com.inco.model.GenUsuario;

@Repository
public interface PerfilUsuarioRepository extends JpaRepository<GenPerfilUsuario, Integer> {
    List<GenPerfilUsuario> findByUsuario(GenUsuario usuario);
}
