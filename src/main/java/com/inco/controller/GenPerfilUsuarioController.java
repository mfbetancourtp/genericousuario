package com.inco.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inco.dto.GenPerfilUsuarioDto;
import com.inco.service.GenPerfilUsuarioService;

@RestController
@RequestMapping("/api/perfil-usuarios")
public class GenPerfilUsuarioController {

    @Autowired
    private GenPerfilUsuarioService genPerfilUsuarioService;

    @GetMapping
    public List<GenPerfilUsuarioDto> getAll() {
    	System.out.println("Estoy desde aqui ");
        return genPerfilUsuarioService.getAllPerfilUsuarios();
    }

    @PostMapping
    public GenPerfilUsuarioDto create(@RequestBody GenPerfilUsuarioDto dto) {
        return genPerfilUsuarioService.createPerfilUsuario(dto);
    }
    @PutMapping("/{id}")
    public ResponseEntity<GenPerfilUsuarioDto> updatePerfilUsuario(
            @PathVariable Integer id,
            @RequestBody GenPerfilUsuarioDto perfilUsuarioDto) {
        
        GenPerfilUsuarioDto updatedPerfilUsuario = genPerfilUsuarioService.updatePerfilUsuario(id, perfilUsuarioDto);
        return ResponseEntity.ok(updatedPerfilUsuario);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        genPerfilUsuarioService.deletePerfilUsuario(id);
    }
}