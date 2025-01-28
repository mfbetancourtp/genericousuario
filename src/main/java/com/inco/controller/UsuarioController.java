package com.inco.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inco.dto.GenUsuarioDto;
import com.inco.service.GenUsuarioService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private GenUsuarioService genUsuarioService;

    @GetMapping
    public ResponseEntity<List<GenUsuarioDto>> getAllUsuarios() {
        List<GenUsuarioDto> usuarios = genUsuarioService.getAllUsuarios();
        if (usuarios.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(usuarios, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GenUsuarioDto> getUsuarioById(@PathVariable Integer id) {
        GenUsuarioDto usuario = genUsuarioService.getUsuarioById(id);
        return usuario != null 
            ? new ResponseEntity<>(usuario, HttpStatus.OK)
            : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<GenUsuarioDto> createUsuario(@RequestBody GenUsuarioDto genUsuarioDto) {
        GenUsuarioDto usuarioCreado = genUsuarioService.createUsuario(genUsuarioDto);
        return new ResponseEntity<>(usuarioCreado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GenUsuarioDto> updateUsuario(@PathVariable Integer id, @RequestBody GenUsuarioDto genUsuarioDto) {
        GenUsuarioDto usuarioActualizado = genUsuarioService.updateUsuario(id, genUsuarioDto);
        return usuarioActualizado != null 
            ? new ResponseEntity<>(usuarioActualizado, HttpStatus.OK)
            : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Integer id) {
        boolean deleted = genUsuarioService.deleteUsuario(id);
        return deleted ? new ResponseEntity<>(HttpStatus.NO_CONTENT) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}