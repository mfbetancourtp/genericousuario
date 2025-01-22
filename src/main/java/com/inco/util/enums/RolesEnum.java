package com.inco.util.enums;

public enum RolesEnum {
	ADMIN(1,"ADMIN"),
	ASIGNADOR(7,"ASIGNADOR"),
	REFERENCIADOR(2,"REFERENCIADOR"),
	VISITADOR(3,"VISITADOR"),
	POLIGRAFISTA(4,"POLIGRAFISTA"),
	REVISOR(5,"REVISOR"),
	CLIENTE(6,"CLIENTE");
	
	private Integer id;
	private String nombre;
	
	RolesEnum(Integer id, String nombre) {
		this.id = id;
		this.nombre = nombre;
	}
	public Integer getId() {
		return id;
	}
	public String getNombre() {
		return nombre;
	}

	
	
}
