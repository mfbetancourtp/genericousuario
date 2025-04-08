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
    public List<GenUsuarioDto> getAll() {
        return genUsuarioService.getAllUsuarios();
    }
    
//    @GetMapping("/pages")
//    public ResponseEntity<Page<GenUsuarioDto>> getPaginacionUsuarios(@RequestParam Integer page, @RequestParam Integer size )throws ArqIncoException{
//    	System.out.println("LLegue");
//    	Page<GenUsuarioDto> genUsuario = genUsuarioService.getAllPaginacion(page, size);
//    	if (genUsuario.isEmpty()) {
//    		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
//    		
//    	}else {
//    		return new ResponseEntity<Page<GenUsuarioDto>>(genUsuario,HttpStatus.OK);
//
//		}
//    }
    
    @GetMapping("/pages")
    public ResponseEntity<Page<GenUsuarioDto>> getPaginacionUsuarios(
            @RequestParam Integer page,
            @RequestParam Integer size) throws ArqIncoException {
    	System.out.println("hehehehe");

        Page<GenUsuarioDto> genUsuario = genUsuarioService.getAllPaginacion(page, size);

        if (genUsuario.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(genUsuario, HttpStatus.OK); // <<< Esta línea devuelve el Page con todo
        }
    }
    
	@PostMapping("/create")
	public ResponseEntity<GenUsuarioDto> createUsuario(@RequestBody GenUsuarioDto usuario)throws ArqIncoException{
		System.out.println("create");
		GenUsuarioDto newUsuario=genUsuarioService.createUsuario(usuario);
		return new ResponseEntity<GenUsuarioDto>(newUsuario,HttpStatus.CREATED);
	}
	
	@PutMapping("/update")
	public ResponseEntity<GenUsuarioDto> updateUsuario(@RequestBody GenUsuarioDto usuario){
		GenUsuarioDto usuarioActualizado=genUsuarioService.updateUsuario(usuario);
		return new ResponseEntity<GenUsuarioDto>(usuarioActualizado,HttpStatus.OK);
	}
	
	
	
	
	
	

//    @PostMapping
//    public GenUsuarioDto create(@RequestBody GenUsuarioDto dto) {
//        return genUsuarioService.createUsuario(dto);
//    }

//    @PutMapping("/{id}")
//    public GenUsuarioDto update(@PathVariable Integer id, @RequestBody GenUsuarioDto dto) {
//        return genUsuarioService.updateUsuario(id, dto);
//    }
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Integer id) {
//        genUsuarioService.deleteUsuario(id);
//    }
}