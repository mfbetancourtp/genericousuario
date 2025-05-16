package com.inco.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.inco.model.GenPermisoPerfil;

import jakarta.transaction.Transactional;

@Repository
public interface GenPermisoPerfilRepository extends JpaRepository<GenPermisoPerfil, Integer> {

    @Query("SELECT p.permisoCodigo FROM GenPermisoPerfil p WHERE p.idPerfil = :idPerfil AND p.idAplicacion = :idAplicacion")
    List<String> findPermisosByPerfilAndAplicacion(@Param("idPerfil") Integer idPerfil, @Param("idAplicacion") Integer idAplicacion);

    void deleteByIdPerfilAndIdAplicacion(Integer idPerfil, Integer idAplicacion);
    
    @Transactional
    void deleteByIdPerfil(Integer idPerfil);

}