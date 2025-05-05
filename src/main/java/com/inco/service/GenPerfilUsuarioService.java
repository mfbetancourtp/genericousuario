	package com.inco.service;
	
	import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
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

    @Autowired private GenAplicacionRepository aplicacionRepository;
    @Autowired private GenPerfilRepository perfilRepository;
    @Autowired private GenPerfilUsuarioRepository perfilUsuarioRepository;
    @Autowired private GenClienteRepository clienteRepository;
    @Autowired private GenUsuarioRepository usuarioRepository;
    @Autowired private Entid4114Repository entid4114Repository;

    @Autowired private GenAplicacionMapper aplicacionMapper;
    @Autowired private GenPerfilMapper perfilMapper;
    @Autowired private GenPerfilUsuarioMapper perfilUsuarioMapper;
    @Autowired private GenClienteMapper clienteMapper;
    @Autowired private GenUsuarioMapper usuarioMapper;

    public Page<GenPerfilUsuarioDto> getAllPerfilUsuariosPaginado(int page, int size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "id"));
        Page<GenPerfilUsuario> entidades = perfilUsuarioRepository.findAllWithJoins(pageable);
        return entidades.map(perfilUsuarioMapper::toDto);
    }

    public Page<GenPerfilUsuarioDto> filtrarPorUsuarioLogin(String login, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        return perfilUsuarioRepository.findAllWithJoins(pageable) // aún no filtra por login, puedes hacerlo luego
                .map(perfilUsuarioMapper::toDto);
    }

    public GenPerfilUsuarioDto createPerfilUsuario(GenPerfilUsuarioDto dto) {
        Integer idUsuario = dto.getIdUsuario().getId();
        Integer idPerfil = dto.getIdPerfil().getId();
        Integer idAplicacion = dto.getIdAplicacion().getId();

        boolean yaExiste = perfilUsuarioRepository.existsByUsuario_IdAndPerfil_IdAndAplicacion_Id(
            idUsuario, idPerfil, idAplicacion
        );

        if (yaExiste) {
            throw new RuntimeException("Ya existe una relación con el usuario, perfil y aplicación proporcionados.");
        }

        GenPerfil perfil = perfilRepository.findById(idPerfil)
            .orElseThrow(() -> new RuntimeException("Perfil no encontrado"));

        GenUsuario usuario = usuarioRepository.findById(idUsuario)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        GenAplicacion aplicacion = aplicacionRepository.findById(idAplicacion)
            .orElseThrow(() -> new RuntimeException("Aplicación no encontrada"));

        GenPerfilUsuario perfilUsuario = new GenPerfilUsuario();
        perfilUsuario.setPerfil(perfil);
        perfilUsuario.setUsuario(usuario);
        perfilUsuario.setAplicacion(aplicacion);

        return perfilUsuarioMapper.toDto(perfilUsuarioRepository.save(perfilUsuario));
    }

    public boolean existeRelacion(Integer idUsuario, Integer idPerfil, Integer idAplicacion) {
        return perfilUsuarioRepository.existsByUsuario_IdAndPerfil_IdAndAplicacion_Id(idUsuario, idPerfil, idAplicacion);
    }

    public GenPerfilUsuarioDto updatePerfilUsuario(Integer id, GenPerfilUsuarioDto dto) {
        GenPerfilUsuario existente = perfilUsuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No encontrado"));

        GenPerfil perfil = perfilRepository.findById(dto.getIdPerfil().getId())
                .orElseThrow(() -> new RuntimeException("Perfil no encontrado"));
        GenUsuario usuario = usuarioRepository.findById(dto.getIdUsuario().getId().intValue())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        GenAplicacion aplicacion = aplicacionRepository.findById(dto.getIdAplicacion().getId())
                .orElseThrow(() -> new RuntimeException("Aplicación no encontrada"));

        existente.setPerfil(perfil);
        existente.setUsuario(usuario);
        existente.setAplicacion(aplicacion);

        return perfilUsuarioMapper.toDto(perfilUsuarioRepository.save(existente));
    }

    public void deletePerfilUsuario(Integer id) {
        if (!perfilUsuarioRepository.existsById(id)) {
            throw new RuntimeException("No existe el registro");
        }
        perfilUsuarioRepository.deleteById(id);
    }

    public List<GenPerfilUsuarioDto> getAllPerfilUsuarios() {
        return perfilUsuarioMapper.toDtoList(perfilUsuarioRepository.findAll());
    }
}