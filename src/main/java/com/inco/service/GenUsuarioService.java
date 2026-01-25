package com.inco.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.arq.inco.core.ArqIncoException;
import com.arq.inco.core.ExceptionType;
import com.inco.dto.GenUsuarioDto;
import com.inco.mapper.GenUsuarioMapper;
import com.inco.model.GenAplicacion;
import com.inco.model.GenCliente;
import com.inco.model.GenUsuario;
import com.inco.repository.GenAplicacionRepository;
import com.inco.repository.GenClienteRepository;
import com.inco.repository.GenUsuarioRepository;
import com.inco.util.enums.MensajesErrorEnum;

@Service
public class GenUsuarioService {

    @Autowired
    private GenAplicacionRepository aplicacionRepository;

    @Autowired
    private GenClienteRepository clienteRepository;

    @Autowired
    private GenUsuarioRepository usuarioRepository;

    @Autowired
    private GenUsuarioMapper usuarioMapper;

    // ✅ 1. LISTADO COMPLETO (FILTRADO POR APP)
    // Este método corrige la llamada en el endpoint @GetMapping sin paginación
    public List<GenUsuarioDto> getAllUsuarios(String aplicacionNombre) {
        if (aplicacionNombre != null && !aplicacionNombre.isEmpty()) {
            return usuarioMapper.toDtoList(usuarioRepository.findAllByAplicacionNombre(aplicacionNombre));
        }
        return usuarioMapper.toDtoList(usuarioRepository.findAll());
    }
    
    // Método legacy por si acaso (aunque getAllUsuarios(String) lo cubre)
    public List<GenUsuarioDto> getAllUsuarios() {
        return getAllUsuarios(null);
    }

    // ✅ 2. LISTADO PAGINADO (FILTRADO POR APP)
    // ESTE ES EL MÉTODO QUE TE DABA ERROR "UNDEFINED"
    public Page<GenUsuarioDto> getAllPaginacion(Integer page, Integer size, String aplicacion) {
        // Ordenamos por login
        PageRequest request = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "usuarioLogin"));
        
        Page<GenUsuario> usuarios;

        if (aplicacion != null && !aplicacion.isEmpty()) {
            // Buscamos solo los de la aplicación
            usuarios = usuarioRepository.findByAplicacion(aplicacion, request);
        } else {
            // Buscamos todos (cargando cliente para evitar lazy init errors si el mapper lo usa)
            usuarios = usuarioRepository.findAllWithCliente(request); 
        }
        
        return usuarios.map(usuarioMapper::mapDto);
    }

    // ✅ 3. CREAR USUARIO (CON ASIGNACIÓN DE APP)
    public GenUsuarioDto createUsuario(GenUsuarioDto usuarioDto, String nombreAplicacion) {

        // Validar Cliente
        GenCliente cliente = clienteRepository.findById(usuarioDto.getClienteId())
                .orElseThrow(() -> new ArqIncoException(ExceptionType.NO_CONTENT, "Cliente no encontrado"));

        // Mapear
        GenUsuario newUsuario = usuarioMapper.mapModelConClave(usuarioDto);
        newUsuario.setCliente(cliente);

        // Asignar Aplicación
        if (nombreAplicacion != null && !nombreAplicacion.isEmpty()) {
            GenAplicacion app = aplicacionRepository.findByNombre(nombreAplicacion);
            if (app == null) {
                throw new ArqIncoException(ExceptionType.NO_CONTENT, 
                    "La aplicación '" + nombreAplicacion + "' no existe.");
            }
            newUsuario.setAplicacion(app);
        }

        // Validar duplicado (Login único global)
        Optional<GenUsuario> usuarioExistente = usuarioRepository.findByUsuarioLoginAndDocumento(
                newUsuario.getUsuarioLogin(), newUsuario.getDocumento());

        if (usuarioExistente.isPresent()) {
            throw new ArqIncoException(ExceptionType.CONFLICT,
                    MensajesErrorEnum.MSG_ERR_USUARIO_EXISTENTE.getMensaje());
        }

        return usuarioMapper.mapDto(usuarioRepository.save(newUsuario));
    }

    // ✅ 4. ACTUALIZAR USUARIO
    public GenUsuarioDto updateUsuario(GenUsuarioDto usuarioDto) {
        GenUsuario usuarioActual = usuarioRepository.findById(usuarioDto.getId())
            .orElseThrow(() -> new ArqIncoException(ExceptionType.NO_CONTENT,
                MensajesErrorEnum.MSG_ERR_NO_REGISTRO_ASOCIADO.getMensaje()));

        GenCliente cliente = clienteRepository.findById(usuarioDto.getClienteId())
            .orElseThrow(() -> new ArqIncoException(ExceptionType.NO_CONTENT, "Cliente no encontrado"));

        usuarioActual.setNombre(usuarioDto.getNombre());
        usuarioActual.setUsuarioLogin(usuarioDto.getUsuarioLogin());
        usuarioActual.setApellidos(usuarioDto.getApellidos());
        usuarioActual.setContacto(usuarioDto.getContacto());
        usuarioActual.setDocumento(usuarioDto.getDocumento());
        usuarioActual.setCorreo(usuarioDto.getCorreo());
        usuarioActual.setEstado(usuarioDto.getEstado());
        usuarioActual.setCliente(cliente);
        
        // NOTA: Normalmente no cambiamos la aplicación en un update simple, 
        // así que se mantiene la que tenía.

        return usuarioMapper.mapDto(usuarioRepository.save(usuarioActual));
    }
    
    // ✅ 5. BUSCAR POR LOGIN
    public List<GenUsuarioDto> getUsuario(String usuarioLogin) {
        GenUsuario recurso = usuarioRepository.findByUsuarioLogin(usuarioLogin);
        if (recurso == null) return List.of();
        return List.of(usuarioMapper.mapDto(recurso));
    }
}