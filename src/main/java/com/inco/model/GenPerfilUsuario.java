package com.inco.model;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;

/**
 * The persistent class for the gen_perfil_usuario database table.
 */
@Entity
public class GenPerfilUsuario implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@SequenceGenerator(name="gen_perfil_usuario_seq_generator", sequenceName="sicu:informix.gen_perfil_usuario_seq", allocationSize = 1)
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="gen_perfil_usuario_seq_generator")
	private int id;

	// bi-directional many-to-one association to GenPerfil
	@ManyToOne
	@JoinColumn(name="id_perfil")
	private GenPerfil perfil;

	// bi-directional many-to-one association to GenUsuario
	@ManyToOne
	@JoinColumn(name="id_usuario")
	private GenUsuario usuario;

	// bi-directional many-to-one association to GenAplicacion
	@ManyToOne
	@JoinColumn(name="id_aplicacion")
	private GenAplicacion aplicacion;

	public GenPerfilUsuario() {
	}

	public int getId() {
		return this.id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public GenPerfil getPerfil() {
		return this.perfil;
	}

	public void setPerfil(GenPerfil perfil) {
		this.perfil = perfil;
	}

	public GenUsuario getUsuario() {
		return this.usuario;
	}

	public void setUsuario(GenUsuario usuario) {
		this.usuario = usuario;
	}

	public GenAplicacion getAplicacion() {
		return this.aplicacion;
	}

	public void setAplicacion(GenAplicacion aplicacion) {
		this.aplicacion = aplicacion;
	}
}
