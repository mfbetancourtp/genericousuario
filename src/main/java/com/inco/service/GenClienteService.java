package com.inco.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.inco.dto.GenClienteDto;
import com.inco.mapper.GenClienteMapper;
import com.inco.model.GenAplicacion;
import com.inco.model.GenCliente;
import com.inco.repository.GenAplicacionRepository;
import com.inco.repository.GenClienteRepository;

@Service
public class GenClienteService {

    private final GenClienteRepository genClienteRepository;
    private final GenClienteMapper genClienteMapper;
    private final GenAplicacionRepository aplicacionRepository;

    // Constructor
    public GenClienteService(GenClienteRepository genClienteRepository,
                             @Qualifier("genClienteMapperDecorator") GenClienteMapper genClienteMapper,
                             GenAplicacionRepository aplicacionRepository) {
        this.genClienteRepository = genClienteRepository;
        this.genClienteMapper = genClienteMapper;
        this.aplicacionRepository = aplicacionRepository;
    }

    // ✅ MÉTODO CORREGIDO: Acepta 'aplicacionNombre'
    public Page<GenClienteDto> getAllClientesPaginado(Integer page, Integer size, String aplicacionNombre) {
        // Ordenamos por nombre
        PageRequest pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "nombre"));

        // Si viene la aplicación, filtramos
        if (aplicacionNombre != null && !aplicacionNombre.isEmpty()) {
            return genClienteRepository.findByAplicacionNombre(aplicacionNombre, pageable)
                    .map(genClienteMapper::toDto);
        }
        
        // Si no, devolvemos todos
        return genClienteRepository.findAll(pageable).map(genClienteMapper::toDto);
    }

    // ✅ MÉTODO DE CREACIÓN (Con soporte Multitenant)
    public GenClienteDto createCliente(GenClienteDto clienteDto, String nombreAplicacion) {
        GenCliente cliente = genClienteMapper.toEntity(clienteDto);
        
        if (nombreAplicacion != null && !nombreAplicacion.isEmpty()) {
            GenAplicacion app = aplicacionRepository.findByNombre(nombreAplicacion);
            if (app != null) {
                cliente.setAplicacion(app);
            }
        }
        cliente = genClienteRepository.save(cliente);
        return genClienteMapper.toDto(cliente);
    }
    
    // Sobrecarga para compatibilidad (opcional)
    public GenClienteDto createCliente(GenClienteDto clienteDto) {
        return createCliente(clienteDto, null);
    }

    // Resto de métodos (update, delete, filtrarPorNombre)...
    public Page<GenClienteDto> filtrarPorNombre(String nombre, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        return genClienteRepository.findByNombreContainingIgnoreCase(nombre, pageable)
                .map(genClienteMapper::toDto);
    }

    public GenClienteDto updateCliente(Integer id, GenClienteDto dto) {
        GenCliente existing = genClienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        existing.setNombre(dto.getNombre());
        existing.setCodigo(dto.getCodigo());
        existing.setSucursal(dto.getSucursal());
        existing.setTipo(dto.getTipo());
        existing.setEstado(dto.getEstado());
        // No actualizamos la aplicación aquí para no mover clientes accidentalmente
        return genClienteMapper.toDto(genClienteRepository.save(existing));
    }

    public void deleteCliente(Integer id) {
        genClienteRepository.deleteById(id);
    }
}