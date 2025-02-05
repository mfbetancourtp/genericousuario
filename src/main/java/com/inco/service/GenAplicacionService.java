package com.inco.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inco.dto.GenAplicacionDto;
import com.inco.mapper.GenAplicacionMapper;
import com.inco.mapper.GenClienteMapper;
import com.inco.mapper.GenPerfilMapper;
import com.inco.mapper.GenPerfilUsuarioMapper;
import com.inco.mapper.GenUsuarioMapper;
import com.inco.model.GenAplicacion;
import com.inco.repository.Entid4114Repository;
import com.inco.repository.GenAplicacionRepository;
import com.inco.repository.GenClienteRepository;
import com.inco.repository.GenPerfilRepository;
import com.inco.repository.GenPerfilUsuarioRepository;
import com.inco.repository.GenUsuarioRepository;

@Service
public class GenAplicacionService {
    @Autowired
    private GenAplicacionRepository aplicacionRepository;

    @Autowired
    private GenPerfilRepository perfilRepository;

    @Autowired
    private GenPerfilUsuarioRepository perfilUsuarioRepository;

    @Autowired
    private GenClienteRepository clienteRepository;

    @Autowired
    private GenUsuarioRepository usuarioRepository;

    @Autowired
    private Entid4114Repository entid4114Repository;

    @Autowired
    private GenAplicacionMapper aplicacionMapper;

    @Autowired
    private GenPerfilMapper perfilMapper;

    @Autowired
    private GenPerfilUsuarioMapper perfilUsuarioMapper;

    @Autowired
    private GenClienteMapper clienteMapper;

    @Autowired
    private GenUsuarioMapper usuarioMapper;
	
	
	
    public GenAplicacionDto createAplicacion(GenAplicacionDto dto) {
        GenAplicacion aplicacion = aplicacionMapper.toEntity(dto);
        return aplicacionMapper.toDto(aplicacionRepository.save(aplicacion));
    }

    public List<GenAplicacionDto> getAllAplicaciones() {
        return aplicacionMapper.toDtoList(aplicacionRepository.findAll());
    }

    public GenAplicacionDto updateAplicacion(Integer id, GenAplicacionDto dto) {
        GenAplicacion aplicacion = aplicacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aplicación no encontrada"));
        aplicacion.setNombre(dto.getNombre());
        return aplicacionMapper.toDto(aplicacionRepository.save(aplicacion));
    }

    public void deleteAplicacion(Integer id) {
        aplicacionRepository.deleteById(id);
    }


}
