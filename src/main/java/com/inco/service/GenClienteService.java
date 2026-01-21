package com.inco.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.inco.dto.GenClienteDto;
import com.inco.mapper.GenClienteMapper;
import com.inco.model.GenAplicacion; // <--- IMPORTANTE
import com.inco.model.GenCliente;
import com.inco.repository.GenAplicacionRepository; // <--- IMPORTANTE
import com.inco.repository.GenClienteRepository;

@Service
public class GenClienteService {

    private final GenClienteRepository genClienteRepository;
    private final GenClienteMapper genClienteMapper;
    // 1. Declaramos la variable del repositorio de aplicaciones
    private final GenAplicacionRepository aplicacionRepository; 

    // Constructor con inyección de dependencias
    public GenClienteService(GenClienteRepository genClienteRepository,
                             @Qualifier("genClienteMapperDecorator") GenClienteMapper genClienteMapper,
                             GenAplicacionRepository aplicacionRepository) { // <--- 2. Lo agregamos aquí
        this.genClienteRepository = genClienteRepository;
        this.genClienteMapper = genClienteMapper;
        this.aplicacionRepository = aplicacionRepository; // <--- 3. Lo asignamos aquí
    }

    // --- MÉTODOS ---

    // Método Modificado para Crear con Aplicación
    public GenClienteDto createCliente(GenClienteDto clienteDto, String nombreAplicacion) {
        GenCliente cliente = genClienteMapper.toEntity(clienteDto);
        
        // Si nos envían una aplicación, la buscamos y la asignamos
        if (nombreAplicacion != null && !nombreAplicacion.isEmpty()) {
            // Buscamos la app por nombre. 
            // Asegúrate de que GenAplicacionRepository tenga este método: findByNombre(String nombre)
            GenAplicacion app = aplicacionRepository.findByNombre(nombreAplicacion);
            
            if (app != null) {
                cliente.setAplicacion(app);
            }
        }

        cliente = genClienteRepository.save(cliente);
        return genClienteMapper.toDto(cliente);
    }
    
    // Método anterior (sobrecarga) por si algo antiguo lo llama sin app
    public GenClienteDto createCliente(GenClienteDto clienteDto) {
        return createCliente(clienteDto, null);
    }

    // Método Modificado para Listar con Filtro
    public Page<GenClienteDto> getAllClientesPaginado(Integer page, Integer size, String aplicacionNombre) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "nombre"));

        if (aplicacionNombre != null && !aplicacionNombre.isEmpty()) {
            return genClienteRepository.findByAplicacionNombre(aplicacionNombre, pageable)
                    .map(genClienteMapper::toDto);
        }
        return genClienteRepository.findAll(pageable).map(genClienteMapper::toDto);
    }

    // ... (El resto de tus métodos: updateCliente, deleteCliente, etc. quedan igual) ...
    
    public Page<GenClienteDto> filtrarPorNombre(String nombre, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        return genClienteRepository.findByNombreContainingIgnoreCase(nombre, pageable)
                .map(genClienteMapper::toDto);
    }

    public List<GenClienteDto> getAllClientes() {
        return genClienteMapper.toDtoList(genClienteRepository.findAll());
    }

    public GenClienteDto getClienteById(Integer id) {
        GenCliente cliente = genClienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        return genClienteMapper.toDto(cliente);
    }

    public GenClienteDto updateCliente(Integer id, GenClienteDto clienteDto) {
        GenCliente existingCliente = genClienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        existingCliente.setNombre(clienteDto.getNombre());
        existingCliente.setCodigo(clienteDto.getCodigo());
        existingCliente.setSucursal(clienteDto.getSucursal());
        existingCliente.setTipo(clienteDto.getTipo());
        existingCliente.setEstado(clienteDto.getEstado());

        return genClienteMapper.toDto(genClienteRepository.save(existingCliente));
    }

    public void deleteCliente(Integer id) {
        if (!genClienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente no encontrado");
        }
        genClienteRepository.deleteById(id);
    }
}