package com.inco.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inco.model.Entid4114;
import com.inco.model.Entid4114Id;
import com.inco.model.GenCliente;
import com.inco.repository.Entid4114Repository;
import com.inco.repository.GenClienteRepository;

@Service
public class GenClienteService {

    @Autowired
    private GenClienteRepository genClienteRepository;

    @Autowired
    private Entid4114Repository entid4114Repository;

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
//    public GenCliente createCliente(GenCliente cliente) {
//        if (cliente.getEntid4114() != null) {
//            // Verificar si el registro de Entid4114 existe
//            Entid4114Id entid4114Id = new Entid4114Id(
//                    cliente.getEntid4114().getCodigo(),
//                    cliente.getEntid4114().getSucursal()
//            );
//
//            Entid4114 entid4114 = entid4114Repository.findById(entid4114Id)
//                    .orElseThrow(() -> new RuntimeException("Entid4114 no encontrado con los valores: "
//                            + "codigo=" + cliente.getEntid4114().getCodigo() + ", sucursal=" + cliente.getEntid4114().getSucursal()));
//
//            // Asociar el registro de Entid4114 existente
//            cliente.setEntid4114(entid4114);
//        }
//
//        return genClienteRepository.save(cliente);
//    }
    
    public GenCliente createCliente(GenCliente cliente) {
        // Verificar si ya existe un cliente con el mismo código y sucursal
        Optional<GenCliente> existente = genClienteRepository.findByCodigoAndSucursal(cliente.getCodigo(), cliente.getSucursal());
        if (existente.isPresent()) {
            throw new RuntimeException("El cliente ya existe con el código: " + cliente.getCodigo() + " y sucursal: " + cliente.getSucursal());
        }

        // Guardar el nuevo cliente
        return genClienteRepository.save(cliente);
    }
    
    public GenCliente createOrUpdateCliente(GenCliente cliente) {
        // Verificar si ya existe un cliente con el mismo código y sucursal
        Optional<GenCliente> existente = genClienteRepository.findByCodigoAndSucursal(cliente.getCodigo(), cliente.getSucursal());

        if (existente.isPresent()) {
            GenCliente clienteExistente = existente.get();
            // Actualizar los campos del cliente existente
            clienteExistente.setNombre(cliente.getNombre());
            clienteExistente.setTipo(cliente.getTipo());
            clienteExistente.setEstado(cliente.getEstado());
            // Actualiza la relación con Entid4114 si aplica
            if (cliente.getEntid4114() != null) {
                Entid4114Id entid4114Id = new Entid4114Id(cliente.getEntid4114().getCodigo(), cliente.getEntid4114().getSucursal());
                Entid4114 entid4114 = entid4114Repository.findById(entid4114Id)
                        .orElseThrow(() -> new RuntimeException("Entid4114 no encontrado con los valores proporcionados."));
                clienteExistente.setEntid4114(entid4114);
            }
            return genClienteRepository.save(clienteExistente);
        }

        // Si no existe, crear un nuevo cliente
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

        // Manejar la relación con Entid4114 si está presente
        if (clienteDetails.getEntid4114() != null) {
            Entid4114Id entid4114Id = new Entid4114Id(
                    clienteDetails.getEntid4114().getCodigo(),
                    clienteDetails.getEntid4114().getSucursal()
            );

            Entid4114 entid4114 = entid4114Repository.findById(entid4114Id)
                    .orElseThrow(() -> new RuntimeException("Entid4114 no encontrado con los valores: "
                            + "codigo=" + clienteDetails.getEntid4114().getCodigo() + ", sucursal=" + clienteDetails.getEntid4114().getSucursal()));

            cliente.setEntid4114(entid4114);
        }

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