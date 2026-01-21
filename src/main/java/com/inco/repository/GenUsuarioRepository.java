package com.inco.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.inco.model.GenUsuario;

@Repository
public interface GenUsuarioRepository extends JpaRepository<GenUsuario, Integer> {

    GenUsuario findByUsuarioLogin(String usuarioLogin);

    // Mantenemos tu query original por si se usa en otro lado, pero la nueva es la de abajo
    @Query("SELECT u FROM GenUsuario u JOIN FETCH u.cliente")
    Page<GenUsuario> findAllWithCliente(Pageable pageable);

    // --- NUEVA QUERY PARA FILTRAR POR APP ---
    // Selecciona el usuario y su cliente, PERO solo si el usuario tiene un perfil en la aplicación dada.
    // Ajusta 'GenPerfilUsuario' y 'GenAplicacion' a como se llamen tus Entidades en Java.
    @Query(value = "SELECT u FROM GenUsuario u " +
            "JOIN FETCH u.cliente " +
            "WHERE u.id IN (" +
            "    SELECT p.usuario.id FROM GenPerfilUsuario p " +
            "    JOIN p.aplicacion a " +
            "    WHERE a.nombre = :nombreAplicacion" +
            ")",
    countQuery = "SELECT count(u) FROM GenUsuario u " +
                 "WHERE u.id IN (" +
                 "    SELECT p.usuario.id FROM GenPerfilUsuario p " +
                 "    JOIN p.aplicacion a " +
                 "    WHERE a.nombre = :nombreAplicacion" +
                 ")")
    Page<GenUsuario> findByAplicacion(@Param("nombreAplicacion") String nombreAplicacion, Pageable pageable);

    @Query("SELECT u FROM GenUsuario u WHERE u.usuarioLogin = :usuarioLogin AND u.documento = :documento")
    Optional<GenUsuario> findByUsuarioLoginAndDocumento(@Param("usuarioLogin") String usuarioLogin, @Param("documento") String documento);    
}