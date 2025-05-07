package com.inco.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inco.model.GenPermisoPerfil;
import com.inco.repository.GenPermisoPerfilRepository;

@Service
public class GenPermisoPerfilService {

    @Autowired
    private GenPermisoPerfilRepository permisoPerfilRepository;

    public List<String> getPermisos(Integer idPerfil, Integer idAplicacion) {
        return permisoPerfilRepository.findPermisosByPerfilAndAplicacion(idPerfil, idAplicacion);
    }

    public void actualizarPermisos(Integer idPerfil, Integer idAplicacion, List<String> permisos) {
        // Eliminar existentes
        permisoPerfilRepository.deleteByIdPerfilAndIdAplicacion(idPerfil, idAplicacion);

        // Guardar nuevos
        List<GenPermisoPerfil> nuevos = permisos.stream().map(codigo -> {
            GenPermisoPerfil p = new GenPermisoPerfil();
            p.setIdPerfil(idPerfil);
            p.setIdAplicacion(idAplicacion);
            p.setPermisoCodigo(codigo);
            return p;
        }).toList();

        permisoPerfilRepository.saveAll(nuevos);
    }
}