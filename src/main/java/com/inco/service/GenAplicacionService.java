//package com.inco.service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.inco.model.GenAplicacion;
//
//@Service
//
//public class GenAplicacionService {
//
//    @Autowired
//    private GenAplicacionRepository repository;
//
//    @Autowired
//    private GenAplicacionMapper mapper;
//
//    public GenAplicacionDTO create(GenAplicacionDTO aplicacionDTO) {
//        GenAplicacion entity = mapper.toEntity(aplicacionDTO);
//        return mapper.toDTO(repository.save(entity));
//    }
//
//    public List<GenAplicacionDTO> readAll() {
//        return repository.findAll().stream().map(mapper::toDTO).collect(Collectors.toList());
//    }
//
//    public GenAplicacionDTO update(Long id, GenAplicacionDTO aplicacionDTO) {
//        return repository.findById(id)
//                .map(entity -> {
//                    entity.setNombre(aplicacionDTO.getNombre());
//                    return mapper.toDTO(repository.save(entity));
//                })
//                .orElseThrow(() -> new ResourceNotFoundException("Aplicacion not found"));
//    }
//
//    public void delete(Long id) {
//        repository.findById(id)
//                .ifPresent(repository::delete);
//    }
//}
