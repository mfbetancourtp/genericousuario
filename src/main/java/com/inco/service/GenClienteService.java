package com.inco.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inco.model.GenCliente;
import com.inco.repository.GenClienteRepository;

@Service
public class GenClienteService {

    @Autowired
    private GenClienteRepository genClienteRepository;

    // Obtener todos los clientes
    public List<GenCliente> getAllClientes() {
        return genClienteRepository.findAll();
    }

    // Obtener un cliente por su ID
    public GenCliente getClienteById(Integer id) {
        return genClienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con el ID: " + id));
    }

    // Crear un cliente
    public GenCliente createCliente(GenCliente cliente) {
        return genClienteRepository.save(cliente);
    }

    // Actualizar un cliente existente
    public GenCliente updateCliente(Integer id, GenCliente clienteDetails) {
        GenCliente cliente = genClienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con el ID: " + id));

        cliente.setNombre(clienteDetails.getNombre());
        cliente.setCodigo(clienteDetails.getCodigo());
        cliente.setSucursal(clienteDetails.getSucursal());
        cliente.setTipo(clienteDetails.getTipo());
        cliente.setEstado(clienteDetails.getEstado());
        // Otros campos...

        return genClienteRepository.save(cliente);
    }

    // Eliminar un cliente por su ID
    public void deleteCliente(Integer id) {
        if (!genClienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente no encontrado con el ID: " + id);
        }
        genClienteRepository.deleteById(id);
    }
}