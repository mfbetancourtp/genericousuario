package com.inco.dto;

import java.io.Serializable;

public class GenUsuarioDto implements Serializable {
	   private static final long serialVersionUID = 1L;



	private Integer id;
	private String usuarioLogin;
	private String nombre;
	private String apellidos;
	private char estado;
	private String correo;
	private String contacto;
	private String documento;
	private Integer clienteId; // Cambia de Long a Integer
	private GenClienteDto cliente;

	//getters y setters




	public String getUsuarioLogin() {
		return usuarioLogin;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setUsuarioLogin(String usuarioLogin) {
		this.usuarioLogin = usuarioLogin;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	
	


	public char getEstado() {
		return estado;
	}

	public void setEstado(char estado) {
		this.estado = estado;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getContacto() {
		return contacto;
	}

	public void setContacto(String contacto) {
		this.contacto = contacto;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public GenClienteDto getCliente() {
		return cliente;
	}

	public void setCliente(GenClienteDto cliente) {
		this.cliente = cliente;
	}

	public Integer getClienteId() {
		return clienteId;
	}

	public void setClienteId(Integer clienteId) {
		this.clienteId = clienteId;
	}
	
	



}
