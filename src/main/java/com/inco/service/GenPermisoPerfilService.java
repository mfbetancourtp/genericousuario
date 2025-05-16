package com.inco.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inco.model.GenPermisoPerfil;
import com.inco.repository.GenPermisoPerfilRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Service
public class GenPermisoPerfilService {

    @Autowired
    private GenPermisoPerfilRepository permisoPerfilRepository;

    public List<String> getPermisos(Integer idPerfil, Integer idAplicacion) {
        return permisoPerfilRepository.findPermisosByPerfilAndAplicacion(idPerfil, idAplicacion);
    }


    @Transactional // ✅ Necesario para permitir delete/save
    public void actualizarPermisos(Integer idPerfil, Integer idAplicacion, List<String> permisos) {
        System.out.println("Eliminando permisos existentes para perfil " + idPerfil + ", aplicación " + idAplicacion);
        permisoPerfilRepository.deleteByIdPerfilAndIdAplicacion(idPerfil, idAplicacion);

        if (permisos != null && !permisos.isEmpty()) {
            List<GenPermisoPerfil> nuevos = permisos.stream().map(codigo -> {
                GenPermisoPerfil p = new GenPermisoPerfil();
                p.setIdPerfil(idPerfil);
                p.setIdAplicacion(idAplicacion);
                p.setPermisoCodigo(codigo);
                return p;
            }).toList();

            permisoPerfilRepository.saveAll(nuevos);
            System.out.println("Permisos guardados: " + permisos);
        } else {
            System.out.println("No hay permisos seleccionados para guardar.");
        }
    }
    
    
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void eliminarPermisosPorPerfil(Long perfilId) {
        List<GenPermisoPerfil> permisos = entityManager
            .createQuery("SELECT p FROM GenPermisoPerfil p WHERE p.perfil.id = :perfilId", GenPermisoPerfil.class)
            .setParameter("perfilId", perfilId)
            .getResultList();

        for (GenPermisoPerfil permiso : permisos) {
            entityManager.remove(permiso); // Esto requiere una transacción activa
        }
    }
}