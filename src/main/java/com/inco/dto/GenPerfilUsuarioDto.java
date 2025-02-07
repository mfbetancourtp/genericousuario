package com.inco.dto;

import java.io.Serializable;

public class GenPerfilUsuarioDto implements Serializable {
	private static final long serialVersionUID = 1L;

    private Integer id;
    private GenPerfilDto idPerfil;       // ID del perfil
    private GenUsuarioDto idUsuario;      // ID del usuario
    private GenAplicacionDto idAplicacion;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public GenPerfilDto getIdPerfil() {
		return idPerfil;
	}
	public void setIdPerfil(GenPerfilDto idPerfil) {
		this.idPerfil = idPerfil;
	}
	public GenUsuarioDto getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(GenUsuarioDto idUsuario) {
		this.idUsuario = idUsuario;
	}
	public GenAplicacionDto getIdAplicacion() {
		return idAplicacion;
	}
	public void setIdAplicacion(GenAplicacionDto idAplicacion) {
		this.idAplicacion = idAplicacion;
	}
	@Override
	public String toString() {
		return "GenPerfilUsuarioDto [id=" + id + ", idPerfil=" + idPerfil + ", idUsuario=" + idUsuario
				+ ", idAplicacion=" + idAplicacion + "]";
	}  
    
    


    
    
}
