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
 * The persistent class for the gen_aplicacion database table.
 * 
 */
@Entity
@Table(name = "gen_aplicacion", schema = "sicu", catalog = "sicu")
@NamedQueries({
    @NamedQuery(name = "GenAplicacion.findAll", query = "SELECT g FROM GenAplicacion g"),
    @NamedQuery(name = "GenAplicacion.findByName", query = "SELECT g FROM GenAplicacion g WHERE g.nombre = ?1")
})
public class GenAplicacion implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name = "gen_aplicacion_seq_generator", sequenceName = "gen_aplicacion_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_aplicacion_seq_generator")
    private int id;

    private String nombre;

    public GenAplicacion() {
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

    @Override
    public String toString() {
        return "GenAplicacion{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
