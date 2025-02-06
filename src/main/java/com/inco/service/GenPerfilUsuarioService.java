package com.inco.service;

import java.util.List;
import java.util.Optional;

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
        GenPerfil perfil = perfilRepository.findById(dto.getIdPerfil())
                .orElseThrow(() -> new RuntimeException("Perfil no encontrado"));
        GenUsuario usuario = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        GenAplicacion aplicacion = aplicacionRepository.findById(dto.getIdAplicacion())
                .orElseThrow(() -> new RuntimeException("Aplicación no encontrada"));

        GenPerfilUsuario perfilUsuario = new GenPerfilUsuario();
        perfilUsuario.setPerfil(perfil);
        perfilUsuario.setUsuario(usuario);
        perfilUsuario.setAplicacion(aplicacion);

        return perfilUsuarioMapper.toDto(perfilUsuarioRepository.save(perfilUsuario));
    }

    public List<GenPerfilUsuarioDto> getAllPerfilUsuarios() {
        return perfilUsuarioMapper.toDtoList(perfilUsuarioRepository.findAll());
    }
    
    public GenPerfilUsuarioDto updatePerfilUsuario(Integer id, GenPerfilUsuarioDto perfilUsuarioDto) {
        Optional<GenPerfilUsuario> existingPerfilUsuarioOpt = perfilUsuarioRepository.findById(id);
        
        if (existingPerfilUsuarioOpt.isPresent()) {
            GenPerfilUsuario existingPerfilUsuario = existingPerfilUsuarioOpt.get();
            
            // Actualizar los campos relevantes
            existingPerfilUsuario.setPerfil(perfilUsuarioMapper.toEntity(perfilUsuarioDto).getPerfil());
            existingPerfilUsuario.setUsuario(perfilUsuarioMapper.toEntity(perfilUsuarioDto).getUsuario());
            existingPerfilUsuario.setAplicacion(perfilUsuarioMapper.toEntity(perfilUsuarioDto).getAplicacion());

            // Guardar la entidad actualizada
            GenPerfilUsuario updatedPerfilUsuario = perfilUsuarioRepository.save(existingPerfilUsuario);
            
            return perfilUsuarioMapper.toDto(updatedPerfilUsuario);
        } else {
            throw new RuntimeException("Perfil de usuario con ID " + id + " no encontrado.");
        }
    }


    public void deletePerfilUsuario(Integer id) {
        perfilUsuarioRepository.deleteById(id);
    }
	

}
