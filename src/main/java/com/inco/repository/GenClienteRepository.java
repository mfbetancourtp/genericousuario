package com.inco.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inco.model.GenCliente;

@Repository
public interface GenClienteRepository extends JpaRepository<GenCliente, Integer> {
    GenCliente findByCodigoAndSucursal(Short codigo, Short sucursal);
    Page<GenCliente> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);

}
