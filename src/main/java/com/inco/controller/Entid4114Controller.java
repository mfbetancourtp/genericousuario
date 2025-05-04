package com.inco.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.inco.dto.Entid4114Dto;
import com.inco.service.Entid4114Service;

@RestController
@RequestMapping("/api/entid4114")
public class Entid4114Controller {

    @Autowired
    private Entid4114Service entid4114Service;

    @GetMapping
    public List<Entid4114Dto> getAll() {
        return entid4114Service.getAllEntid4114();
    }
    
//    @GetMapping("/pages")
//    public Page<Entid4114Dto> getAllPaginado(@RequestParam(defaultValue = "0") int page,
//                                             @RequestParam(defaultValue = "25") int size) {
//        Pageable pageable = PageRequest.of(page, size);
//        return entid4114Service.getAllEntid4114Paginado(pageable);
//    }
//    
    
    @GetMapping("/pages")
    public Page<Entid4114Dto> getEntidadesFiltradas(
            @RequestParam(defaultValue = "") String nombre,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return entid4114Service.getEntidadesFiltradas(nombre, page, size);
    }
    // Crear un listar  con paginacion para que la consulta no sea tan demorada. 

    @GetMapping("/{codigo}/{sucursal}")
    public Entid4114Dto getByCodigoAndSucursal(@PathVariable Short codigo, @PathVariable Short sucursal) {
        return entid4114Service.getEntid4114ByCodigoAndSucursal(codigo, sucursal);
    }
}
