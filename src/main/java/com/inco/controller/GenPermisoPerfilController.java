package com.inco.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
    public ResponseEntity<?> actualizarPermisos(
        @RequestParam Integer idPerfil,
        @RequestParam Integer idAplicacion,
        @RequestBody List<String> permisos
    ) {
        try {
            System.out.println("Recibidos: " + permisos);
            permisoPerfilService.actualizarPermisos(idPerfil, idAplicacion, permisos);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al actualizar permisos: " + e.getMessage());
        }
    }
    

    @DeleteMapping("/perfil/{perfilId}")
    public ResponseEntity<?> eliminarPermisosPorPerfil(@PathVariable Long perfilId) {
        try {
            permisoPerfilService.eliminarPermisosPorPerfil(perfilId);
            return ResponseEntity.ok().body("Permisos eliminados para el perfil " + perfilId);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al eliminar permisos: " + e.getMessage());
        }
    }

}