package com.inco.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
	
	
	
	
	    public GenUsuarioDto createUsuario(GenUsuarioDto dto) {
	        GenCliente cliente = clienteRepository.findById(dto.getClienteId())
	                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

	        GenUsuario usuario = usuarioMapper.toEntity(dto);
	        usuario.setCliente(cliente);

	        return usuarioMapper.toDto(usuarioRepository.save(usuario));
	    }

	    public List<GenUsuarioDto> getAllUsuarios() {
	        return usuarioMapper.toDtoList(usuarioRepository.findAll());
	    }

	    public GenUsuarioDto updateUsuario(Integer id, GenUsuarioDto dto) {
	        GenUsuario usuario = usuarioRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

	        usuario.setUsuarioLogin(dto.getUsuarioLogin());
	        usuario.setNombre(dto.getNombre());
	        usuario.setApellidos(dto.getApellidos());
	        usuario.setEstado(dto.getEstado());
	        usuario.setCorreo(dto.getCorreo());
	        usuario.setContacto(dto.getContacto());
	        usuario.setDocumento(dto.getDocumento());

	        return usuarioMapper.toDto(usuarioRepository.save(usuario));
	    }

	    public void deleteUsuario(Integer id) {
	        usuarioRepository.deleteById(id);
	    }
 
}