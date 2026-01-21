package com.inco.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.inco.model.GenCliente;

@Repository
public interface GenClienteRepository extends JpaRepository<GenCliente, Integer> {
    
    GenCliente findByCodigoAndSucursal(Short codigo, Short sucursal);
    
    // --- AGREGA ESTO (SOLUCIÓN AL SEGUNDO ERROR) ---
    Page<GenCliente> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);
    // -----------------------------------------------

    @Query("SELECT c FROM GenCliente c " +
           "JOIN c.aplicacion a " +
           "WHERE a.nombre = :nombreAplicacion")
    Page<GenCliente> findByAplicacionNombre(@Param("nombreAplicacion") String nombreAplicacion, Pageable pageable);

}