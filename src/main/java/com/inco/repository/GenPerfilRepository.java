package com.inco.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inco.model.GenPerfil;

@Repository
public interface GenPerfilRepository extends JpaRepository<GenPerfil, Integer> {
    GenPerfil findByNombre(String nombre);
}
