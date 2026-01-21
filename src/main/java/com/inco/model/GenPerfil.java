package com.inco.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/**
 * The persistent class for the gen_perfil database table.
 * 
 */
@Entity
@Table(name = "gen_perfil", schema = "informix", catalog = "sicu")
@NamedQueries({
    @NamedQuery(name = "GenPerfil.findAll", query = "SELECT p FROM GenPerfil p"),
    @NamedQuery(name = "GenPerfil.findByName", query = "SELECT p FROM GenPerfil p WHERE p.nombre = :nombre")
})
public class GenPerfil implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "gen_perfil_seq_generator", sequenceName = "gen_perfil_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_perfil_seq_generator")
    private Integer id; 

    @Column(name = "nombre", nullable = false, unique = true)
    private String nombre;

    @Column(name = "descripcion", nullable = false)
    private String descripcion;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_aplicacion")
    private GenAplicacion aplicacion;
    
    public GenAplicacion getAplicacion() {
		return aplicacion;
	}


	public void setAplicacion(GenAplicacion aplicacion) {
		this.aplicacion = aplicacion;
	}


	public GenPerfil() {
    }


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

  
    

}
