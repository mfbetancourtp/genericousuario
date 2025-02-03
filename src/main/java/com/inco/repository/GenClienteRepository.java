package com.inco.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inco.model.GenCliente;

@Repository
public interface GenClienteRepository extends JpaRepository<GenCliente, Integer> {

    // Buscar clientes por nombre
    List<GenCliente> findByNombre(String nombre);

    // Buscar clientes por estado (Activo/Inactivo)
    List<GenCliente> findByEstado(char estado);

    // Buscar cliente por código y sucursal
    Optional<GenCliente> findByCodigoAndSucursal(short codigo, short sucursal);
    
}