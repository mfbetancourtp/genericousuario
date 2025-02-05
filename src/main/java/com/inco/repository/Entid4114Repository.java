package com.inco.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inco.model.Entid4114;
import com.inco.model.Entid4114Id;

@Repository
public interface Entid4114Repository extends JpaRepository<Entid4114, Entid4114Id> {
    Optional<Entid4114> findByCodigoAndSucursal(Short codigo, Short sucursal);
}
