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
import com.inco.model.GenCliente;
import com.inco.repository.GenClienteRepository;

@Service
public class GenClienteService {

    private final GenClienteRepository genClienteRepository;
    private final GenClienteMapper genClienteMapper;

    // ✅ Constructor con inyección explícita del mapper decorador
    public GenClienteService(GenClienteRepository genClienteRepository,
                             @Qualifier("genClienteMapperDecorator") GenClienteMapper genClienteMapper) {
        this.genClienteRepository = genClienteRepository;
        this.genClienteMapper = genClienteMapper;
    }
    public Page<GenClienteDto> filtrarPorNombre(String nombre, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        return genClienteRepository.findByNombreContainingIgnoreCase(nombre, pageable)
                .map(genClienteMapper::toDto);
    }

    public List<GenClienteDto> getAllClientes() {
        return genClienteMapper.toDtoList(genClienteRepository.findAll());
    }

    public Page<GenClienteDto> getAllClientesPaginado(Integer page, Integer size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "nombre"));
        return genClienteRepository.findAll(pageable).map(genClienteMapper::toDto);
    }

    public GenClienteDto getClienteById(Integer id) {
        GenCliente cliente = genClienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        return genClienteMapper.toDto(cliente);
    }

    public GenClienteDto createCliente(GenClienteDto clienteDto) {
        GenCliente cliente = genClienteMapper.toEntity(clienteDto);
        cliente = genClienteRepository.save(cliente);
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
