package com.inco.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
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

import com.inco.dto.GenPerfilUsuarioDto;
import com.inco.service.GenPerfilUsuarioService;

@RestController
@RequestMapping("/api/perfil-usuarios")
public class GenPerfilUsuarioController {

    @Autowired
    private GenPerfilUsuarioService genPerfilUsuarioService;
    @GetMapping("/pages")
    public ResponseEntity<Page<GenPerfilUsuarioDto>> getPerfilUsuariosPaginados(
            @RequestParam Integer page,
            @RequestParam Integer size,
            @RequestParam(required = false) String aplicacion) { // <--- Nuevo param

        // Pasamos la aplicación al servicio
        Page<GenPerfilUsuarioDto> perfiles = genPerfilUsuarioService.getAllPerfilUsuariosPaginado(page, size, aplicacion);
        
        if (perfiles.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(perfiles, HttpStatus.OK);
    }

//    @GetMapping("/filtrar")
//    public ResponseEntity<Page<GenPerfilUsuarioDto>> filtrarPorUsuarioLogin(
//            @RequestParam String login,
//            @RequestParam Integer page,
//            @RequestParam Integer size) {
//
//        Page<GenPerfilUsuarioDto> filtrados = genPerfilUsuarioService.filtrarPorUsuarioLogin(login, page, size);
//        return new ResponseEntity<>(filtrados, HttpStatus.OK);
//    }
    
    @GetMapping("/exists")
    public ResponseEntity<Boolean> verificarExistencia(
        @RequestParam Integer idUsuario,
        @RequestParam Integer idPerfil,
        @RequestParam Integer idAplicacion) {

        boolean existe = genPerfilUsuarioService.existeRelacion(idUsuario, idPerfil, idAplicacion);
        return ResponseEntity.ok(existe);
    }


//    @PostMapping("/create")
//    public GenPerfilUsuarioDto create(@RequestBody GenPerfilUsuarioDto dto) {
//        return genPerfilUsuarioService.createPerfilUsuario(dto);
//    }
    
    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody GenPerfilUsuarioDto dto) {
        try {
            return ResponseEntity.ok(genPerfilUsuarioService.createPerfilUsuario(dto));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body("Ya existe una asignación para este usuario, perfil y aplicación.");
        }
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