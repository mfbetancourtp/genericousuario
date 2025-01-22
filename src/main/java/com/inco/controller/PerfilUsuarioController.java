package com.inco.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inco.model.GenPerfilUsuario;
import com.inco.model.GenUsuario;
import com.inco.repository.UsuarioRepository;
import com.inco.service.PerfilUsuarioService;

@RestController
@RequestMapping("/perfiles-usuario")
public class PerfilUsuarioController {

    @Autowired
    private PerfilUsuarioService perfilUsuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/{usuarioId}")
    public ResponseEntity<List<GenPerfilUsuario>> obtenerPerfiles(@PathVariable Integer usuarioId) {
        Optional<GenUsuario> usuarioOpt = usuarioRepository.findById(usuarioId);
        if (usuarioOpt.isPresent()) {
            return ResponseEntity.ok(perfilUsuarioService.obtenerPerfilesPorUsuario(usuarioOpt.get()));
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
//    prueba 
}