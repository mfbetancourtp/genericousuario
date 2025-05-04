package com.inco.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.inco.dto.Entid4114Dto;
import com.inco.mapper.Entid4114Mapper;
import com.inco.model.Entid4114;
import com.inco.repository.Entid4114Repository;

@Service
public class Entid4114Service {

    @Autowired
    private Entid4114Repository entid4114Repository;
    

    @Autowired
    private Entid4114Mapper entid4114Mapper;
    @Autowired
    private Entid4114Repository entidRepository;
    
    @Autowired
    public Entid4114Service(Entid4114Repository entid4114Repository, Entid4114Mapper entid4114Mapper) {
        this.entid4114Repository = entid4114Repository;
        this.entid4114Mapper = entid4114Mapper;
    }
    
    public Page<Entid4114Dto> getEntidadesFiltradas(String nombre, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return entid4114Repository
                .findByNombreContainingIgnoreCaseAndCodigoLessThanAndSucursalAndEstado(
                    nombre, (short) 211, (short) 0, "A", pageable)
                .map(entid4114Mapper::toDto);
    }
    public Page<Entid4114Dto> getAll(Pageable pageable) {
        return entidRepository.findAll(pageable).map(entidad -> {
            // Asegúrate de tener un mapper o usar ModelMapper si es necesario
            Entid4114Dto dto = new Entid4114Dto();
            dto.setCodigo(entidad.getCodigo());
            dto.setNombre(entidad.getNombre());
            return dto;
        });
    }

    // Obtener todos los registros
    public List<Entid4114Dto> getAllEntid4114() {
        List<Entid4114> entities = entid4114Repository.findAll();
        return entities.stream()
                .map(entid4114Mapper::toDto)
                .collect(Collectors.toList());
    }
    
    public Page<Entid4114Dto> getAllEntid4114Paginado(Pageable pageable) {
        return entid4114Repository.findAll(pageable)
                .map(entid4114Mapper::toDto); // Usa un mapper si lo tienes
    }

    // Obtener un registro por código y sucursal
    public Entid4114Dto getEntid4114ByCodigoAndSucursal(Short codigo, Short sucursal) {
        Entid4114 entity = entid4114Repository.findByCodigoAndSucursal(codigo, sucursal)
                .orElseThrow(() -> new RuntimeException("No se encontró Entid4114 con código: " + codigo + " y sucursal: " + sucursal));
        return entid4114Mapper.toDto(entity);
    }
    


}

