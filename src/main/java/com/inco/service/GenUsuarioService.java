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
import com.inco.mapper.GenAplicacionMapper;
import com.inco.mapper.GenClienteMapper;
import com.inco.mapper.GenPerfilMapper;
import com.inco.mapper.GenPerfilUsuarioMapper;
import com.inco.mapper.GenUsuarioMapper;
import com.inco.model.GenCliente;
import com.inco.model.GenUsuario;
import com.inco.repository.Entid4114Repository;
import com.inco.repository.GenAplicacionRepository;
import com.inco.repository.GenClienteRepository;
import com.inco.repository.GenPerfilRepository;
import com.inco.repository.GenPerfilUsuarioRepository;
import com.inco.repository.GenUsuarioRepository;
import com.inco.util.enums.MensajesErrorEnum;

@Service
public class GenUsuarioService {
	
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
	
	
	
	


	    public List<GenUsuarioDto> getAllUsuarios() {
	        return usuarioMapper.toDtoList(usuarioRepository.findAll());
	    }
	    

	    
	    public Page<GenUsuarioDto> getAllPaginacion(Integer page, Integer size, String aplicacion) {
	        // Mantenemos el ordenamiento por usuarioLogin
	        PageRequest request = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "usuarioLogin"));
	        
	        Page<GenUsuario> usuarios;

	        // Validamos si nos están enviando el nombre de la aplicación (Ej: "JUDICIALIZACION" o "INCOEXPLORER")
	        if (aplicacion != null && !aplicacion.isEmpty()) {
	            // Lógica nueva: Busca solo usuarios asociados a esa APP
	            // Nota: Asegúrate de haber agregado 'findByAplicacion' en tu Repository como vimos en el paso anterior
	            usuarios = usuarioRepository.findByAplicacion(aplicacion, request);
	        } else {
	            // Lógica antigua (Fallback): Si no envían app, trae todos (comportamiento por defecto)
	            usuarios = usuarioRepository.findAllWithCliente(request);
	        }
	        
	        // Convertimos los usuarios a DTOs
	        return usuarios.map(usuarioMapper::mapDto);
	    }
	    
	    
	    public GenUsuarioDto createUsuario(GenUsuarioDto usuarioDto) {
	        // Buscar cliente por ID enviado
	        GenCliente cliente = clienteRepository.findById(usuarioDto.getClienteId())
	            .orElseThrow(() -> new ArqIncoException(ExceptionType.NO_CONTENT, "Cliente no encontrado"));

	        GenUsuario newUsuario = usuarioMapper.mapModelConClave(usuarioDto);
	        newUsuario.setCliente(cliente); // << aquí le asignas el cliente

	        // Validación
	        Optional<GenUsuario> usuarioExistente = usuarioRepository.findByUsuarioLoginAndDocumento(
	            newUsuario.getUsuarioLogin(), newUsuario.getDocumento());

	        if (usuarioExistente.isPresent()) {
	            throw new ArqIncoException(ExceptionType.CONFLICT,
	                    MensajesErrorEnum.MSG_ERR_USUARIO_EXISTENTE.getMensaje());
	        }

	        return usuarioMapper.mapDto(usuarioRepository.save(newUsuario));
	    }

		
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
	        usuarioActual.setCliente(cliente); // << importante

	        return usuarioMapper.mapDto(usuarioRepository.save(usuarioActual));
	    }
	    
		
		
	    public List<GenUsuarioDto> getUsuario(String usuarioLogin) {
	    	GenUsuario recurso = usuarioRepository.findByUsuarioLogin(usuarioLogin);
	    	if (recurso == null) return List.of();
	    	return List.of(usuarioMapper.mapDto(recurso));
	    }

 
}