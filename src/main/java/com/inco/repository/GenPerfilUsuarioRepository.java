package com.inco.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inco.model.GenPerfilUsuario;

@Repository
public interface GenPerfilUsuarioRepository extends JpaRepository<GenPerfilUsuario, Integer> {
    List<GenPerfilUsuario> findByUsuarioId(Integer idUsuario);
    List<GenPerfilUsuario> findByAplicacionId(Integer idAplicacion);
    List<GenPerfilUsuario> findByPerfilId(Integer idPerfil);
}