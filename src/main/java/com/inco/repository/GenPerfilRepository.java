package com.inco.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inco.model.GenPerfil;

@Repository
public interface PerfilRepository extends JpaRepository<GenPerfil, Integer> {
}