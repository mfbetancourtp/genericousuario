package com.inco.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inco.model.GenCliente;

@Repository
public interface ClienteRepository extends JpaRepository<GenCliente, Integer> {
}