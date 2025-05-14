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
    GenUsuario findByUsuarioLogin(String usuarioLogin);
    
	@Query("SELECT u FROM GenUsuario u JOIN FETCH u.cliente")
	Page<GenUsuario> findAllWithCliente(Pageable pageable);
	@Query("SELECT u FROM GenUsuario u WHERE u.usuarioLogin = :usuarioLogin AND u.documento = :documento")
	Optional<GenUsuario> findByUsuarioLoginAndDocumento(@Param("usuarioLogin") String usuarioLogin, @Param("documento") String documento);	
	
	List<GenUsuario> findByUsuario(String usuario);

	
}