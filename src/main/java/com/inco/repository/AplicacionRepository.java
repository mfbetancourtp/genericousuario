package com.inco.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inco.model.GenAplicacion;

@Repository
public interface AplicacionRepository extends JpaRepository<GenAplicacion, Integer> {
}