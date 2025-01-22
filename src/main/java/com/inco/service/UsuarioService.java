package com.inco.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inco.model.GenUsuario;
import com.inco.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public GenUsuario crearUsuario(GenUsuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Optional<GenUsuario> buscarPorLogin(String login) {
        return usuarioRepository.findByUsuarioLogin(login);
    }
}