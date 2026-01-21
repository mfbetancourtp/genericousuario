package com.inco.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.arq.inco.core.ArqIncoException;
import com.arq.inco.core.ExceptionType;
import com.inco.dto.GenPerfilDto;
import com.inco.mapper.GenAplicacionMapper;
import com.inco.mapper.GenClienteMapper;
import com.inco.mapper.GenPerfilMapper;
import com.inco.mapper.GenPerfilUsuarioMapper;
import com.inco.mapper.GenUsuarioMapper;
import com.inco.model.GenAplicacion;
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
    public GenPerfilDto createPerfil(GenPerfilDto dto, String nombreAplicacion) {
        String nombreNormalizado = dto.getNombre().trim().toUpperCase();

        int duplicados = perfilRepository.countByNombre(nombreNormalizado);
        if (duplicados > 0) {
            throw new ArqIncoException(ExceptionType.CONFLICT, "Ya existe un perfil con ese nombre.");
        }

        dto.setNombre(nombreNormalizado);
        GenPerfil perfil = perfilMapper.toEntity(dto);

        // Si envían nombre de app, la buscamos y asignamos
        if (nombreAplicacion != null && !nombreAplicacion.isEmpty()) {
            GenAplicacion app = aplicacionRepository.findByNombre(nombreAplicacion);
            if (app != null) {
                perfil.setAplicacion(app);
            }
        }

        return perfilMapper.toDto(perfilRepository.save(perfil));
    }
    
    public GenPerfilDto createPerfil(GenPerfilDto dto) {
        return createPerfil(dto, null); 
    }
    // ✅ Actualizar perfil con validación de duplicados
    public GenPerfilDto updatePerfil(Integer id, GenPerfilDto dto) {
        GenPerfil perfil = perfilRepository.findById(id)
            .orElseThrow(() -> new ArqIncoException(ExceptionType.NO_CONTENT, "Perfil no encontrado"));

        String nombreNormalizado = dto.getNombre().trim().toUpperCase();

        int duplicados = perfilRepository.countByNombreExcluyendoId(nombreNormalizado, id);
        if (duplicados > 0) {
            throw new ArqIncoException(ExceptionType.CONFLICT, "Ya existe otro perfil con ese nombre.");
        }

        perfil.setNombre(nombreNormalizado);
        perfil.setDescripcion(dto.getDescripcion());

        return perfilMapper.toDto(perfilRepository.save(perfil));
    }


    // ✅ Obtener todos los perfiles paginados
    public Page<GenPerfilDto> getAllPerfilesPaginado(Integer page, Integer size, String aplicacionNombre) {
        // Agregamos ordenamiento por nombre para que se vea ordenado
        PageRequest request = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "nombre"));
        
        if (aplicacionNombre != null && !aplicacionNombre.isEmpty()) {
            // Usamos el nuevo método del repositorio
            return perfilRepository.findByAplicacionNombre(aplicacionNombre, request)
                    .map(perfilMapper::toDto);
        }

        // Comportamiento por defecto (trae todos)
        Page<GenPerfil> perfiles = perfilRepository.findAll(request);
        return perfiles.map(perfilMapper::toDto);
    }
    

    // ✅ Obtener todos los perfiles sin paginación
    public List<GenPerfilDto> getAllPerfiles() {
        return perfilMapper.toDtoList(perfilRepository.findAll());
    }
    
    

    // ✅ Eliminar perfil
    public void deletePerfil(Integer id) {
        perfilRepository.deleteById(id);
    }
}
