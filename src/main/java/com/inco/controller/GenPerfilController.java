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
    public List<GenPerfilDto> getAll(@RequestParam(required = false) String aplicacion) {
        // Ahora pasamos el parámetro al servicio
        return genPerfilService.getAllPerfiles(aplicacion);
    }
    
    @GetMapping("/pages")
    public ResponseEntity<Page<GenPerfilDto>> getAllPerfiles(
            @RequestParam Integer page,
            @RequestParam Integer size,
            @RequestParam(required = false) String aplicacion) throws ArqIncoException { // Nuevo param

        // Pasamos la aplicación al servicio
        Page<GenPerfilDto> perfiles = genPerfilService.getAllPerfilesPaginado(page, size, aplicacion);

        if (perfiles.isEmpty()) {
            // Si quieres retornar 204 No Content si está vacío:
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); 
            // O si prefieres retornar un page vacío con 200 OK (mejor para tablas vacías):
            // return new ResponseEntity<>(perfiles, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(perfiles, HttpStatus.OK);
        }
    }

    @PostMapping
    public ResponseEntity<GenPerfilDto> create(
            @RequestBody GenPerfilDto dto,
            @RequestParam(required = false) String aplicacion) { // <--- ⚠️ ESTO ES LO QUE FALTA
        
        // Tienes que pasar 'aplicacion' al servicio
        GenPerfilDto nuevo = genPerfilService.createPerfil(dto, aplicacion);
        
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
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
