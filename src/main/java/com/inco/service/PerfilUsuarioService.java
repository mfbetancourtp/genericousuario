package com.inco.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inco.model.GenPerfilUsuario;
import com.inco.model.GenUsuario;
import com.inco.repository.PerfilUsuarioRepository;

@Service
public class PerfilUsuarioService {

    @Autowired
    private PerfilUsuarioRepository perfilUsuarioRepository;

    public List<GenPerfilUsuario> obtenerPerfilesPorUsuario(GenUsuario usuario) {
        return perfilUsuarioRepository.findByUsuario(usuario);
    }
}