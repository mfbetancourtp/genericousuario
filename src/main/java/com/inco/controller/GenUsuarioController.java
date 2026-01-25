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
import com.inco.dto.GenUsuarioDto;
import com.inco.service.GenUsuarioService;

@RestController
@RequestMapping("/api/usuarios")
public class GenUsuarioController {

    @Autowired
    private GenUsuarioService genUsuarioService;

    @GetMapping
    public List<GenUsuarioDto> getAll(@RequestParam(required = false) String aplicacion) {
        return genUsuarioService.getAllUsuarios(aplicacion);
    }
    
    @GetMapping("/pages")
    public ResponseEntity<Page<GenUsuarioDto>> getPaginacionUsuarios(
            @RequestParam Integer page,
            @RequestParam Integer size,
            @RequestParam(required = false) String aplicacion) throws ArqIncoException { // <--- Nuevo Param

        // Pasamos la variable 'aplicacion' al servicio
        Page<GenUsuarioDto> genUsuario = genUsuarioService.getAllPaginacion(page, size, aplicacion);

        if (genUsuario.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(genUsuario, HttpStatus.OK);
        }
    }
    @PostMapping("/create")
    public ResponseEntity<GenUsuarioDto> createUsuario(
            @RequestBody GenUsuarioDto usuario, 
            @RequestParam(required = false) String aplicacion // <--- 1. AGREGAR ESTO
    ) throws ArqIncoException {
        
        System.out.println("Creando usuario para app: " + aplicacion);
        
        // 2. MODIFICAR ESTA LÍNEA (Aquí es donde tienes el error rojo)
        // Antes: genUsuarioService.createUsuario(usuario);
        // Ahora: le pasas también la variable 'aplicacion'
        GenUsuarioDto newUsuario = genUsuarioService.createUsuario(usuario, aplicacion);
        
        return new ResponseEntity<GenUsuarioDto>(newUsuario, HttpStatus.CREATED);
    }
	
	@PutMapping("/update")
	public ResponseEntity<GenUsuarioDto> updateUsuario(@RequestBody GenUsuarioDto usuario){
		GenUsuarioDto usuarioActualizado=genUsuarioService.updateUsuario(usuario);
		return new ResponseEntity<GenUsuarioDto>(usuarioActualizado,HttpStatus.OK);
	}
	
	@GetMapping("/usuario")
	public ResponseEntity<List<GenUsuarioDto>> getUsuario(@RequestParam String usuario){
		List<GenUsuarioDto> usuarios=genUsuarioService.getUsuario(usuario);
		if(usuarios.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}else {
			return new ResponseEntity<List<GenUsuarioDto>>(usuarios,HttpStatus.OK);
		}
	}

}