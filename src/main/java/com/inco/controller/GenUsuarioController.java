package com.inco.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
public class GenUsuarioController {

    @Autowired
    private GenUsuarioService genUsuarioService;

    @GetMapping
    public List<GenUsuarioDto> getAll() {
        return genUsuarioService.getAllUsuarios();
    }

    @PostMapping
    public GenUsuarioDto create(@RequestBody GenUsuarioDto dto) {
        return genUsuarioService.createUsuario(dto);
    }

    @PutMapping("/{id}")
    public GenUsuarioDto update(@PathVariable Integer id, @RequestBody GenUsuarioDto dto) {
        return genUsuarioService.updateUsuario(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        genUsuarioService.deleteUsuario(id);
    }
}