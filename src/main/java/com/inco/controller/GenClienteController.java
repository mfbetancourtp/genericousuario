package com.inco.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inco.model.GenCliente;
import com.inco.service.GenClienteService;

@RestController
@RequestMapping("/api/clientes")
public class GenClienteController {

    @Autowired
    private GenClienteService genClienteService;

    @GetMapping
    public ResponseEntity<List<GenCliente>> getAllClientes() {
        List<GenCliente> clientes = genClienteService.getAllClientes();
        if (clientes.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(clientes, HttpStatus.OK);
    }

    // Obtener un cliente por ID
    @GetMapping("/{id}")
    public ResponseEntity<GenCliente> getClienteById(@PathVariable Integer id) {
        try {
            GenCliente cliente = genClienteService.getClienteById(id);
            return new ResponseEntity<>(cliente, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Crear un nuevo cliente
//    @PostMapping
//    public ResponseEntity<GenCliente> createCliente(@RequestBody GenCliente cliente) {
//        try {
//            GenCliente nuevoCliente = genClienteService.createCliente(cliente);
//            return new ResponseEntity<>(nuevoCliente, HttpStatus.CREATED);
//        } catch (RuntimeException e) {
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//        }
//    }
    
    @PostMapping
    public ResponseEntity<?> createCliente(@RequestBody GenCliente cliente) {
        try {
            // Validación simple (puedes agregar más validaciones según tu lógica)
            if (cliente.getCodigo() <= 0 || cliente.getSucursal() < 0) {
                return ResponseEntity.badRequest().body("El código y la sucursal deben ser valores positivos.");
            }

            // Crear cliente
            GenCliente nuevoCliente = genClienteService.createCliente(cliente);
            return new ResponseEntity<>(nuevoCliente, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            // Manejo de excepciones específicas
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            // Manejo de cualquier otro error inesperado
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error inesperado: " + e.getMessage());
        }
    }

    
    // Actualizar un cliente existente
    @PutMapping("/{id}")
    public ResponseEntity<GenCliente> updateCliente(@PathVariable Integer id, @RequestBody GenCliente clienteDetails) {
        try {
            GenCliente clienteActualizado = genClienteService.updateCliente(id, clienteDetails);
            return new ResponseEntity<>(clienteActualizado, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Eliminar un cliente por su ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCliente(@PathVariable Integer id) {
        try {
            genClienteService.deleteCliente(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}