package com.inco.dto;

import java.io.Serializable;

public class GenClienteDto implements Serializable {
	
	private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private short codigo;
    private short sucursal;
    private char tipo;
    private char estado;
	private String nombreEntidad;
	private String direccionEntidad;
	private String telefonoEntidad;
	private String siglaEntidad;

	private Entid4114Dto entid4114;
    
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
	public short getCodigo() {
		return codigo;
	}
	public void setCodigo(short codigo) {
		this.codigo = codigo;
	}
	public short getSucursal() {
		return sucursal;
	}
	public void setSucursal(short sucursal) {
		this.sucursal = sucursal;
	}
	public char getTipo() {
		return tipo;
	}
	public void setTipo(char tipo) {
		this.tipo = tipo;
	}
	public char getEstado() {
		return estado;
	}
	public void setEstado(char estado) {
		this.estado = estado;
	}
	public Entid4114Dto getEntid4114() {
		return entid4114;
	}
	public void setEntid4114(Entid4114Dto entid4114) {
		this.entid4114 = entid4114;
	}
	public String getNombreEntidad() {
		return nombreEntidad;
	}
	public void setNombreEntidad(String nombreEntidad) {
		this.nombreEntidad = nombreEntidad;
	}
	public String getDireccionEntidad() {
		return direccionEntidad;
	}
	public void setDireccionEntidad(String direccionEntidad) {
		this.direccionEntidad = direccionEntidad;
	}
	public String getTelefonoEntidad() {
		return telefonoEntidad;
	}
	public void setTelefonoEntidad(String telefonoEntidad) {
		this.telefonoEntidad = telefonoEntidad;
	}
	public String getSiglaEntidad() {
		return siglaEntidad;
	}
	public void setSiglaEntidad(String siglaEntidad) {
		this.siglaEntidad = siglaEntidad;
	}
    
    

   
    
}
