package com.inco.model;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/**
 * The persistent class for the gen_perfil database table.
 * 
 */
@Entity
@Table(name = "gen_perfil", schema = "sicu", catalog = "sicu")
@NamedQueries({
    @NamedQuery(name = "GenPerfil.findAll", query = "SELECT g FROM GenPerfil g"),
    @NamedQuery(name = "GenPerfil.findByName", query = "SELECT g FROM GenPerfil g WHERE g.nombre = ?1")
})
public class GenPerfil implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name = "gen_perfil_seq_generator", sequenceName = "gen_perfil_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_perfil_seq_generator")
    private int id;

    private String nombre;

    private String descripcion;

    public GenPerfil() {
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "GenPerfil{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
