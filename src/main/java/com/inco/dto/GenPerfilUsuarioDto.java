package com.inco.dto;

import java.io.Serializable;

public class GenPerfilUsuarioDto implements Serializable {
	private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer idPerfil;       // ID del perfil
    private Integer idUsuario;      // ID del usuario
    private Integer idAplicacion;   // ID de la aplicación
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getIdPerfil() {
		return idPerfil;
	}
	public void setIdPerfil(Integer idPerfil) {
		this.idPerfil = idPerfil;
	}
	public Integer getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}
	public Integer getIdAplicacion() {
		return idAplicacion;
	}
	public void setIdAplicacion(Integer idAplicacion) {
		this.idAplicacion = idAplicacion;
	}
	@Override
	public String toString() {
		return "GenPerfilUsuarioDto [id=" + id + ", idPerfil=" + idPerfil + ", idUsuario=" + idUsuario
				+ ", idAplicacion=" + idAplicacion + "]";
	}
    
    
}
