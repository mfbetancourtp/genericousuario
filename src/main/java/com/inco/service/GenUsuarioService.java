package com.inco.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inco.dto.GenUsuarioDto;
import com.inco.mapper.GenUsuarioMapper;
import com.inco.model.GenCliente;
import com.inco.model.GenUsuario;
import com.inco.repository.GenClienteRepository;
import com.inco.repository.GenUsuarioRepository;

@Service
public class GenUsuarioService {

    @Autowired
    private GenUsuarioRepository genUsuarioRepository;

    @Autowired
    private GenClienteRepository genClienteRepository;

    @Autowired
    private GenUsuarioMapper genUsuarioMapper;

    // Obtener todos los usuarios
    public List<GenUsuarioDto> getAllUsuarios() {
        List<GenUsuario> usuarios = genUsuarioRepository.findAll();
        return genUsuarioMapper.toDtoList(usuarios);
    }

    // Obtener un usuario por ID
    public GenUsuarioDto getUsuarioById(Integer id) {
        GenUsuario usuario = genUsuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con el ID: " + id));
        return genUsuarioMapper.toDto(usuario);
    }

    // Crear un usuario
    public GenUsuarioDto createUsuario(GenUsuarioDto genUsuarioDto) {
        // Validar que el cliente existe
        GenCliente cliente = genClienteRepository.findById(genUsuarioDto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con el ID: " + genUsuarioDto.getClienteId()));

        // Mapear DTO a entidad
        GenUsuario genUsuario = genUsuarioMapper.toEntity(genUsuarioDto);
        genUsuario.setCliente(cliente);

        // Guardar usuario
        GenUsuario usuarioGuardado = genUsuarioRepository.save(genUsuario);
        return genUsuarioMapper.toDto(usuarioGuardado);
    }

    // Actualizar un usuario existente
    public GenUsuarioDto updateUsuario(Integer id, GenUsuarioDto genUsuarioDto) {
        // Verificar si el usuario existe
        GenUsuario usuarioExistente = genUsuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con el ID: " + id));

        // Validar que el cliente asociado existe
        GenCliente cliente = genClienteRepository.findById(genUsuarioDto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con el ID: " + genUsuarioDto.getClienteId()));

        // Actualizar los datos del usuario
        usuarioExistente.setUsuarioLogin(genUsuarioDto.getUsuarioLogin());
        usuarioExistente.setNombre(genUsuarioDto.getNombre());
        usuarioExistente.setApellidos(genUsuarioDto.getApellidos());
        usuarioExistente.setEstado(genUsuarioDto.getEstado().charAt(0)); // Convertir String a char
        usuarioExistente.setCorreo(genUsuarioDto.getCorreo());
        usuarioExistente.setContacto(genUsuarioDto.getContacto());
        usuarioExistente.setDocumento(genUsuarioDto.getDocumento());
        usuarioExistente.setCliente(cliente);

        // Guardar usuario actualizado
        GenUsuario usuarioActualizado = genUsuarioRepository.save(usuarioExistente);
        return genUsuarioMapper.toDto(usuarioActualizado);
    }

    // Eliminar un usuario por ID
    public boolean deleteUsuario(Integer id) {
        if (!genUsuarioRepository.existsById(id)) {
            return false;
        }
        genUsuarioRepository.deleteById(id);
        return true;
    }
}