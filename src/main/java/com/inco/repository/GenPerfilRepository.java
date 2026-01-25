package com.inco.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.inco.model.GenPerfil;

@Repository
public interface GenPerfilRepository extends JpaRepository<GenPerfil, Integer> {
    
    // ✅ VALIDACIÓN 1: Cuenta duplicados
    @Query("SELECT COUNT(p) FROM GenPerfil p WHERE UPPER(p.nombre) = UPPER(:nombre) AND p.aplicacion.nombre = :appNombre")
    long countByNombreAndAplicacion(@Param("nombre") String nombre, @Param("appNombre") String appNombre);

    // ✅ VALIDACIÓN 2: Para el UPDATE
    @Query("SELECT COUNT(p) FROM GenPerfil p WHERE UPPER(p.nombre) = UPPER(:nombre) AND p.aplicacion.nombre = :appNombre AND p.id <> :id")
    long countByNombreAndAplicacionExcluyendoId(@Param("nombre") String nombre, @Param("appNombre") String appNombre, @Param("id") Integer id);
    
    // Permisos
    @Query("SELECT p.permisoCodigo FROM GenPermisoPerfil p WHERE p.idPerfil = :idPerfil AND p.idAplicacion = :idAplicacion")
    List<String> findPermisosByPerfilAndAplicacion(@Param("idPerfil") Integer idPerfil, @Param("idAplicacion") Integer idAplicacion);

    // ✅ ESTE ES EL QUE TE FALTABA (Paginado)
    @Query("SELECT p FROM GenPerfil p JOIN p.aplicacion a WHERE a.nombre = :nombreAplicacion")
    Page<GenPerfil> findByAplicacionNombre(@Param("nombreAplicacion") String nombreAplicacion, Pageable pageable);

    // ✅ Listado para Combos (Sin paginación)
    @Query("SELECT p FROM GenPerfil p JOIN p.aplicacion a WHERE a.nombre = :appName ORDER BY p.nombre ASC")
    List<GenPerfil> findAllByAplicacionNombre(@Param("appName") String appName);
}