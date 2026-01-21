package com.inco.repository;

import java.util.List;

// ❌ BORRA ESTA LÍNEA: import java.awt.print.Pageable; 

// ✅ AGREGA ESTA LÍNEA:
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.inco.model.GenPerfil;

@Repository
public interface GenPerfilRepository extends JpaRepository<GenPerfil, Integer> {
	
    @Query(value = "SELECT COUNT(*) FROM gen_perfil WHERE TRIM(UPPER(nombre)) = :nombre", nativeQuery = true)
    int countByNombre(@Param("nombre") String nombre);

    @Query(value = "SELECT COUNT(*) FROM gen_perfil WHERE TRIM(UPPER(nombre)) = :nombre AND id != :id", nativeQuery = true)
    int countByNombreExcluyendoId(@Param("nombre") String nombre, @Param("id") Integer id);
    
    @Query("SELECT p.permisoCodigo FROM GenPermisoPerfil p WHERE p.idPerfil = :idPerfil AND p.idAplicacion = :idAplicacion")
    List<String> findPermisosByPerfilAndAplicacion(@Param("idPerfil") Integer idPerfil, @Param("idAplicacion") Integer idAplicacion);

    @Query("SELECT p FROM GenPerfil p " +
            "JOIN p.aplicacion a " +
            "WHERE a.nombre = :nombreAplicacion")
     Page<GenPerfil> findByAplicacionNombre(@Param("nombreAplicacion") String nombreAplicacion, Pageable pageable);

}