package com.inco.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.inco.service.GenPermisoPerfilService;

@RestController
@RequestMapping("/api/permisos-perfil")
public class GenPermisoPerfilController {

    @Autowired
    private GenPermisoPerfilService permisoPerfilService;

    @GetMapping
    public ResponseEntity<List<String>> getPermisos(
        @RequestParam Integer idPerfil,
        @RequestParam Integer idAplicacion
    ) {
        List<String> permisos = permisoPerfilService.getPermisos(idPerfil, idAplicacion);
        return ResponseEntity.ok(permisos);
    }

    @PostMapping("/actualizar")
    public ResponseEntity<Void> actualizarPermisos(
        @RequestParam Integer idPerfil,
        @RequestParam Integer idAplicacion,
        @RequestBody List<String> permisos
    ) {
        permisoPerfilService.actualizarPermisos(idPerfil, idAplicacion, permisos);
        return ResponseEntity.ok().build();
    }
}