package com.inco.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inco.dto.GenPerfilUsuarioDto;
import com.inco.mapper.GenAplicacionMapper;
import com.inco.mapper.GenClienteMapper;
import com.inco.mapper.GenPerfilMapper;
import com.inco.mapper.GenPerfilUsuarioMapper;
import com.inco.mapper.GenUsuarioMapper;
import com.inco.model.GenAplicacion;
import com.inco.model.GenPerfil;
import com.inco.model.GenPerfilUsuario;
import com.inco.model.GenUsuario;
import com.inco.repository.Entid4114Repository;
import com.inco.repository.GenAplicacionRepository;
import com.inco.repository.GenClienteRepository;
import com.inco.repository.GenPerfilRepository;
import com.inco.repository.GenPerfilUsuarioRepository;
import com.inco.repository.GenUsuarioRepository;

@Service
public class GenPerfilUsuarioService {
	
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
	
    public GenPerfilUsuarioDto createPerfilUsuario(GenPerfilUsuarioDto dto) {
        GenPerfil perfil = perfilRepository.findById(dto.getIdPerfil().getId())
                .orElseThrow(() -> new RuntimeException("Perfil no encontrado con ID: " + dto.getIdPerfil().getId()));

        GenUsuario usuario = usuarioRepository.findById(dto.getIdUsuario().getId().intValue())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + dto.getIdUsuario().getId()));

        GenAplicacion aplicacion = aplicacionRepository.findById(dto.getIdAplicacion().getId())
                .orElseThrow(() -> new RuntimeException("Aplicación no encontrada con ID: " + dto.getIdAplicacion().getId()));

        GenPerfilUsuario perfilUsuario = new GenPerfilUsuario();
        perfilUsuario.setPerfil(perfil);
        perfilUsuario.setUsuario(usuario);
        perfilUsuario.setAplicacion(aplicacion);

        return perfilUsuarioMapper.toDto(perfilUsuarioRepository.save(perfilUsuario));
    }

    /**
     * Obtener todos los perfiles de usuario
     */
    public List<GenPerfilUsuarioDto> getAllPerfilUsuarios() {
        return perfilUsuarioMapper.toDtoList(perfilUsuarioRepository.findAll());
    }

    /**
     * Actualizar un perfil de usuario
     */
    public GenPerfilUsuarioDto updatePerfilUsuario(Integer id, GenPerfilUsuarioDto perfilUsuarioDto) {
        GenPerfilUsuario existingPerfilUsuario = perfilUsuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Perfil de usuario con ID " + id + " no encontrado."));

        GenPerfil perfil = perfilRepository.findById(perfilUsuarioDto.getIdPerfil().getId())
                .orElseThrow(() -> new RuntimeException("Perfil no encontrado con ID: " + perfilUsuarioDto.getIdPerfil().getId()));

        GenUsuario usuario = usuarioRepository.findById(perfilUsuarioDto.getIdUsuario().getId().intValue())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + perfilUsuarioDto.getIdUsuario().getId()));

        GenAplicacion aplicacion = aplicacionRepository.findById(perfilUsuarioDto.getIdAplicacion().getId())
                .orElseThrow(() -> new RuntimeException("Aplicación no encontrada con ID: " + perfilUsuarioDto.getIdAplicacion().getId()));

        existingPerfilUsuario.setPerfil(perfil);
        existingPerfilUsuario.setUsuario(usuario);
        existingPerfilUsuario.setAplicacion(aplicacion);

        GenPerfilUsuario updatedPerfilUsuario = perfilUsuarioRepository.save(existingPerfilUsuario);
        return perfilUsuarioMapper.toDto(updatedPerfilUsuario);
    }

    /**
     * Eliminar un perfil de usuario
     */
    public void deletePerfilUsuario(Integer id) {
        if (!perfilUsuarioRepository.existsById(id)) {
            throw new RuntimeException("Perfil de usuario con ID " + id + " no encontrado.");
        }
        perfilUsuarioRepository.deleteById(id);
    }
}
