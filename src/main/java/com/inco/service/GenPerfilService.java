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

        // 1. VALIDAR DUPLICADO POR APLICACIÓN
        // Si no mandan aplicación, asumimos validación global o lanzamos error (depende tu lógica)
        if (nombreAplicacion != null && !nombreAplicacion.isEmpty()) {
            long duplicados = perfilRepository.countByNombreAndAplicacion(nombreNormalizado, nombreAplicacion);
            if (duplicados > 0) {
                throw new ArqIncoException(ExceptionType.CONFLICT, 
                    "El perfil '" + nombreNormalizado + "' ya existe en la aplicación " + nombreAplicacion);
            }
        }

        dto.setNombre(nombreNormalizado);
        GenPerfil perfil = perfilMapper.toEntity(dto);

        // 2. ASIGNAR LA APLICACIÓN
        if (nombreAplicacion != null && !nombreAplicacion.isEmpty()) {
            GenAplicacion app = aplicacionRepository.findByNombre(nombreAplicacion);
            if (app == null) {
                throw new ArqIncoException(ExceptionType.NO_CONTENT, "La aplicación indicada no existe.");
            }
            perfil.setAplicacion(app);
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
        
        // Obtenemos el nombre de la app actual del perfil para validar
        String appNombre = (perfil.getAplicacion() != null) ? perfil.getAplicacion().getNombre() : null;

        if (appNombre != null) {
            long duplicados = perfilRepository.countByNombreAndAplicacionExcluyendoId(nombreNormalizado, appNombre, id);
            if (duplicados > 0) {
                throw new ArqIncoException(ExceptionType.CONFLICT, "Ya existe otro perfil con ese nombre en esta aplicación.");
            }
        }

        perfil.setNombre(nombreNormalizado);
        perfil.setDescripcion(dto.getDescripcion());

        return perfilMapper.toDto(perfilRepository.save(perfil));
    }

    // ✅ Obtener todos los perfiles paginados
    public Page<GenPerfilDto> getAllPerfilesPaginado(Integer page, Integer size, String aplicacionNombre) {
        PageRequest request = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "nombre"));
        
        // Si hay aplicación, usamos el filtro
        if (aplicacionNombre != null && !aplicacionNombre.isEmpty()) {
            return perfilRepository.findByAplicacionNombre(aplicacionNombre, request)
                    .map(perfilMapper::toDto);
        }
        
        // Si no, devolvemos todo (o podrías retornar Page.empty() si prefieres forzar la app)
        return perfilRepository.findAll(request).map(perfilMapper::toDto);
    }
    

    // ✅ Obtener todos los perfiles sin paginación
    public List<GenPerfilDto> getAllPerfiles(String aplicacionNombre) {
        if (aplicacionNombre != null && !aplicacionNombre.isEmpty()) {
            return perfilMapper.toDtoList(perfilRepository.findAllByAplicacionNombre(aplicacionNombre));
        }
        return perfilMapper.toDtoList(perfilRepository.findAll());
    }
    

    // ✅ Eliminar perfil
    public void deletePerfil(Integer id) {
        perfilRepository.deleteById(id);
    }
}
