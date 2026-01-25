package com.inco.repository;

import java.util.List;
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

    // Método existente para login
    GenUsuario findByUsuarioLogin(String usuarioLogin);

    // Método existente para validación de duplicados
    @Query("SELECT u FROM GenUsuario u WHERE u.usuarioLogin = :usuarioLogin AND u.documento = :documento")
    Optional<GenUsuario> findByUsuarioLoginAndDocumento(@Param("usuarioLogin") String usuarioLogin, @Param("documento") String documento);

    // ✅ 1. SOLUCIÓN A TU ERROR (Paginado con filtro por App)
    @Query("SELECT u FROM GenUsuario u JOIN FETCH u.cliente WHERE u.aplicacion.nombre = :nombreAplicacion")
    Page<GenUsuario> findByAplicacion(@Param("nombreAplicacion") String nombreAplicacion, Pageable pageable);

    // ✅ 2. LISTADO SIN PAGINACIÓN (Para el método getAllUsuarios)
    @Query("SELECT u FROM GenUsuario u JOIN FETCH u.cliente JOIN u.aplicacion a WHERE a.nombre = :appName")
    List<GenUsuario> findAllByAplicacionNombre(@Param("appName") String appName);

    // ✅ 3. LISTADO GENERAL (Legacy / Admin global)
    @Query("SELECT u FROM GenUsuario u JOIN FETCH u.cliente")
    Page<GenUsuario> findAllWithCliente(Pageable pageable);
}