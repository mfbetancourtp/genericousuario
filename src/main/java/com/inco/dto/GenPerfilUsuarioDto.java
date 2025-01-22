package com.inco.dto;

import java.io.Serializable;

public class GenPerfilUsuarioDto implements Serializable {
	private static final long serialVersionUID = 1L;

	private int id;
	private GenPerfilDto perfil;       // Cambiar a GenPerfilDto
	private GenUsuarioDto usuario;     // Cambiar a GenUsuarioDto
	private GenAplicacionDto aplicacion; // Cambiar a GenAplicacionDto

	// Getters y Setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public GenPerfilDto getPerfil() {
		return perfil;
	}

	public void setPerfil(GenPerfilDto perfil) {
		this.perfil = perfil;
	}

	public GenUsuarioDto getUsuario() {
		return usuario;
	}

	public void setUsuario(GenUsuarioDto usuario) {
		this.usuario = usuario;
	}

	public GenAplicacionDto getAplicacion() {
		return aplicacion;
	}

	public void setAplicacion(GenAplicacionDto aplicacion) {
		this.aplicacion = aplicacion;
	}
}
