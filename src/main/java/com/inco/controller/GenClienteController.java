package com.inco.controller;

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

import com.inco.dto.GenClienteDto;
import com.inco.service.GenClienteService;

@RestController
@RequestMapping("/api/clientes")
public class GenClienteController {

    @Autowired
    private GenClienteService genClienteService;

    // ✅ MODIFICADO: Recibe 'aplicacion' para filtrar
    @GetMapping("/pages")
    public ResponseEntity<Page<GenClienteDto>> getClientesPaginados(
            @RequestParam Integer page,
            @RequestParam Integer size,
            @RequestParam(required = false) String aplicacion) { // Param opcional

        // Llama al servicio pasando la aplicación
        Page<GenClienteDto> clientes = genClienteService.getAllClientesPaginado(page, size, aplicacion);

        if (clientes.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(clientes, HttpStatus.OK);
    }
    
    
    @GetMapping("/filtrar")
    public ResponseEntity<Page<GenClienteDto>> filtrarClientesPorNombre(
            @RequestParam String nombre,
            @RequestParam Integer page,
            @RequestParam Integer size) {
        Page<GenClienteDto> clientes = genClienteService.filtrarPorNombre(nombre, page, size);
        return ResponseEntity.ok(clientes);
    }
    
    
    // ✅ MODIFICADO: Recibe 'aplicacion' para guardar el cliente con la marca correcta
    @PostMapping("/create")
    public ResponseEntity<GenClienteDto> createCliente(
            @RequestBody GenClienteDto dto,
            @RequestParam(required = false) String aplicacion) { // Param opcional
        
        // Llama al nuevo método del servicio que acepta la aplicación
        GenClienteDto nuevo = genClienteService.createCliente(dto, aplicacion);
        
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }
    
    // El update usualmente no cambia la aplicación, pero podrías agregarlo si quisieras mover clientes.
    // Por ahora lo dejamos igual.
    @PutMapping("/update")
    public ResponseEntity<GenClienteDto> updateCliente(@RequestBody GenClienteDto dto) {
        GenClienteDto actualizado = genClienteService.updateCliente(dto.getId(), dto);
        return new ResponseEntity<>(actualizado, HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        genClienteService.deleteCliente(id);
    }
}