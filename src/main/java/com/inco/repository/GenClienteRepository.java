package com.inco.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inco.model.GenCliente;

@Repository
public interface GenClienteRepository extends JpaRepository<GenCliente, Integer> {
    GenCliente findByCodigoAndSucursal(Short codigo, Short sucursal);
}
