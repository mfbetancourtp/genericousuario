package com.inco.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.inco.model.GenPerfilUsuario;

@Repository
public interface GenPerfilUsuarioRepository extends JpaRepository<GenPerfilUsuario, Integer> {

    // Para obtener todos con JOIN FETCH (sin paginación)
    @Query("""
        SELECT pu FROM GenPerfilUsuario pu
        JOIN FETCH pu.perfil
        JOIN FETCH pu.usuario
        JOIN FETCH pu.aplicacion
    """)
    List<GenPerfilUsuario> findAllWithJoins();

    // Para obtener paginados con relaciones (JOIN FETCH simulado con @EntityGraph)
    @EntityGraph(attributePaths = {"perfil", "usuario", "aplicacion"})
    @Query("SELECT pu FROM GenPerfilUsuario pu")
    Page<GenPerfilUsuario> findAllWithJoins(Pageable pageable);

    // Opción por defecto con EntityGraph
    @EntityGraph(attributePaths = {"usuario", "perfil", "aplicacion"})
    Page<GenPerfilUsuario> findAll(Pageable pageable);

    boolean existsByUsuario_IdAndPerfil_IdAndAplicacion_Id(Integer idUsuario, Integer idPerfil, Integer idAplicacion);
    @Query("SELECT pu FROM GenPerfilUsuario pu JOIN pu.aplicacion a WHERE a.nombre = :appName")
    Page<GenPerfilUsuario> findByAplicacionNombre(@Param("appName") String appName, Pageable pageable);
}