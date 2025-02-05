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

import com.inco.dto.GenClienteDto;
import com.inco.service.GenClienteService;

@RestController
@RequestMapping("/api/clientes")
public class GenClienteController {

    @Autowired
    private GenClienteService genClienteService;

    @GetMapping
    public List<GenClienteDto> getAll() {
        return genClienteService.getAllClientes();
    }

    @PostMapping
    public GenClienteDto create(@RequestBody GenClienteDto dto) {
        return genClienteService.createCliente(dto);
    }

    @PutMapping("/{id}")
    public GenClienteDto update(@PathVariable Integer id, @RequestBody GenClienteDto dto) {
        return genClienteService.updateCliente(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        genClienteService.deleteCliente(id);
    }
}

