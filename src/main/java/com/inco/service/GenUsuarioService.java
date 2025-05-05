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
	
	
	
	
//	    public GenUsuarioDto createUsuario(GenUsuarioDto dto) {
//	        GenCliente cliente = clienteRepository.findById(dto.getClienteId())
//	                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
//
//	        GenUsuario usuario = usuarioMapper.toEntity(dto);
//	        usuario.setCliente(cliente);
//
//	        return usuarioMapper.toDto(usuarioRepository.save(usuario));
//	    }

	    public List<GenUsuarioDto> getAllUsuarios() {
	        return usuarioMapper.toDtoList(usuarioRepository.findAll());
	    }
	    
//	    public Page<GenUsuarioDto> getAllPaginacion(Integer page, Integer size){
//	    	PageRequest request = PageRequest.of(page,size, Sort.by(Sort.Direction.ASC,"usuario"));
//	    	Page<GenUsuario> usuarios = usuarioRepository.findAll(request);
//	    	return  usuarios.map(usuarioMapper::toDto);
//	    }
//	    
	    
//	    public Page<GenUsuarioDto> getAllPaginacion(Integer page, Integer size) {
//	        if (page < 0 || size <= 0) {
//	            throw new IllegalArgumentException("Los valores de página y tamaño deben ser mayores que 0");
//	        }
//	        PageRequest request = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "usuarioLogin"));
//	        Page<GenUsuario> usuarios = usuarioRepository.findAll(request);
//	        if (usuarios == null || usuarios.isEmpty()) {
//	            throw new RuntimeException("No se encontraron usuarios en la base de datos.");
//	        }
//	        return usuarios.map(usuarioMapper::toDto);
//	    }
	    
	    public Page<GenUsuarioDto> getAllPaginacion(Integer page, Integer size) {
	        PageRequest request = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "usuarioLogin"));
	        
	        // Llamamos al nuevo método en el repositorio
	        Page<GenUsuario> usuarios = usuarioRepository.findAllWithCliente(request);
	        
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
	    
		
		
	    

//	    public GenUsuarioDto updateUsuario(Integer id, GenUsuarioDto dto) {
//	        GenUsuario usuario = usuarioRepository.findById(id)
//	                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
//
//	        usuario.setUsuarioLogin(dto.getUsuarioLogin());
//	        usuario.setNombre(dto.getNombre());
//	        usuario.setApellidos(dto.getApellidos());
//	        usuario.setEstado(dto.getEstado());
//	        usuario.setCorreo(dto.getCorreo());
//	        usuario.setContacto(dto.getContacto());
//	        usuario.setDocumento(dto.getDocumento());
//
//	        return usuarioMapper.toDto(usuarioRepository.save(usuario));
//	    }
//
//	    public void deleteUsuario(Integer id) {
//	        usuarioRepository.deleteById(id);
//	    }
 
}