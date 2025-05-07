package com.inco.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.arq.inco.core.ArqIncoException;
import com.arq.inco.core.ExceptionType;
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
    
    @GetMapping("/pages")
    public ResponseEntity<Page<GenPerfilDto>> getAllPerfiles(
            @RequestParam Integer page,
            @RequestParam Integer size) throws ArqIncoException {

        Page<GenPerfilDto> perfiles = genPerfilService.getAllPerfilesPaginado(page, size);

        if (perfiles.isEmpty()) {
            throw new ArqIncoException(ExceptionType.NO_CONTENT);
        } else {
            return new ResponseEntity<>(perfiles, HttpStatus.OK);
        }
    }

    @PostMapping
    public GenPerfilDto create(@RequestBody GenPerfilDto dto) {
        return genPerfilService.createPerfil(dto);
    }

    @PutMapping("/update")
    public ResponseEntity<GenPerfilDto> updatePerfil(@RequestBody GenPerfilDto perfil) {
        GenPerfilDto perfilActualizado = genPerfilService.updatePerfil(perfil.getId(), perfil);
        return new ResponseEntity<>(perfilActualizado, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        genPerfilService.deletePerfil(id);
    }


}
