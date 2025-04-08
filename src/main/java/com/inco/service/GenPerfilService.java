package com.inco.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.inco.dto.GenPerfilDto;
import com.inco.mapper.GenAplicacionMapper;
import com.inco.mapper.GenClienteMapper;
import com.inco.mapper.GenPerfilMapper;
import com.inco.mapper.GenPerfilUsuarioMapper;
import com.inco.mapper.GenUsuarioMapper;
import com.inco.model.GenPerfil;
import com.inco.repository.Entid4114Repository;
import com.inco.repository.GenAplicacionRepository;
import com.inco.repository.GenClienteRepository;
import com.inco.repository.GenPerfilRepository;
import com.inco.repository.GenPerfilUsuarioRepository;
import com.inco.repository.GenUsuarioRepository;

@Service
public class GenPerfilService {
	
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
	
    public GenPerfilDto createPerfil(GenPerfilDto dto) {
        GenPerfil perfil = perfilMapper.toEntity(dto);
        return perfilMapper.toDto(perfilRepository.save(perfil));
    }
    
    public Page<GenPerfilDto> getAllPerfilesPaginado(Integer page, Integer size) {
        PageRequest request = PageRequest.of(page, size);
        Page<GenPerfil> perfiles = perfilRepository.findAll(request);
        return perfiles.map(perfilMapper::toDto);
    }

    public List<GenPerfilDto> getAllPerfiles() {
        return perfilMapper.toDtoList(perfilRepository.findAll());
    }

    public GenPerfilDto updatePerfil(Integer id, GenPerfilDto dto) {
        GenPerfil perfil = perfilRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Perfil no encontrado"));
        perfil.setNombre(dto.getNombre());
        perfil.setDescripcion(dto.getDescripcion());
        return perfilMapper.toDto(perfilRepository.save(perfil));
    }

    public void deletePerfil(Integer id) {
        perfilRepository.deleteById(id);
    }


}
