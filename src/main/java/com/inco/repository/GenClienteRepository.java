package com.inco.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.inco.model.GenCliente;

@Repository
public interface GenClienteRepository extends JpaRepository<GenCliente, Integer> {
    
    // Método existente
    GenCliente findByCodigoAndSucursal(Short codigo, Short sucursal);
    
    // Método existente (búsqueda por nombre)
    Page<GenCliente> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);

    // ✅ 1. PAGINADO POR APLICACIÓN (Soluciona tu error principal)
    @Query("SELECT c FROM GenCliente c JOIN c.aplicacion a WHERE a.nombre = :nombreAplicacion")
    Page<GenCliente> findByAplicacionNombre(@Param("nombreAplicacion") String nombreAplicacion, Pageable pageable);

    // ✅ 2. LISTADO SIN PAGINACIÓN (Para combos/selects)
    @Query("SELECT c FROM GenCliente c JOIN c.aplicacion a WHERE a.nombre = :appName ORDER BY c.nombre ASC")
    List<GenCliente> findAllByAplicacionNombre(@Param("appName") String appName);
}