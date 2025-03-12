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

import com.inco.dto.GenAplicacionDto;
import com.inco.service.GenAplicacionService;

@RestController
@RequestMapping("/api/aplicaciones")
public class GenAplicacionController {

    @Autowired
    private GenAplicacionService genAplicacionService;

    @GetMapping("/todas")
    public List<GenAplicacionDto> getAll() {
        return genAplicacionService.getAllAplicaciones();
    }

    @PostMapping
    public GenAplicacionDto create(@RequestBody GenAplicacionDto dto) {
        return genAplicacionService.createAplicacion(dto);
    }

    @PutMapping("/{id}")
    public GenAplicacionDto update(@PathVariable Integer id, @RequestBody GenAplicacionDto dto) {
        return genAplicacionService.updateAplicacion(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        genAplicacionService.deleteAplicacion(id);
    }
}
