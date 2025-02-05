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

import com.inco.dto.GenPerfilDto;
import com.inco.service.GenPerfilService;

@RestController
@RequestMapping("/api/perfiles")
public class GenPerfilController {

    @Autowired
    private GenPerfilService genPerfilService;

    @GetMapping
    public List<GenPerfilDto> getAll() {
        return genPerfilService.getAllPerfiles();
    }

    @PostMapping
    public GenPerfilDto create(@RequestBody GenPerfilDto dto) {
        return genPerfilService.createPerfil(dto);
    }

    @PutMapping("/{id}")
    public GenPerfilDto update(@PathVariable Integer id, @RequestBody GenPerfilDto dto) {
        return genPerfilService.updatePerfil(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        genPerfilService.deletePerfil(id);
    }
}
