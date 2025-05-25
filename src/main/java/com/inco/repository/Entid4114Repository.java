package com.inco.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.inco.model.Entid4114;
import com.inco.model.Entid4114Id;

@Repository
public interface Entid4114Repository extends JpaRepository<Entid4114, Entid4114Id> {
    Optional<Entid4114> findByCodigoAndSucursal(Short codigo, Short sucursal);
    Page<Entid4114> findAll(Pageable pageable);
    Page<Entid4114> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);
//    @Query("SELECT e FROM Entid4114 e WHERE e.codigo < 211 AND e.sucursal = 0 AND e.estado = 'A'")
//    Page<Entid4114> findEntidadesFiltradas(Pageable pageable);
    @Query("""
    	    SELECT e FROM Entid4114 e
    	    WHERE (e.codigo < 211 OR e.codigo = 999)
    	      AND e.sucursal = 0
    	      AND e.estado = 'A'
    	      AND LOWER(e.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))
    	""")
    	Page<Entid4114> findByNombreWithExceptions(@org.springframework.lang.NonNull String nombre, Pageable pageable);

    Page<Entid4114> findByNombreContainingIgnoreCaseAndCodigoLessThanAndSucursalAndEstado(
    String nombre, Short codigo, Short sucursal, String estado, Pageable pageable);

}
