package com.inco.model;

import jakarta.persistence.*;
import java.io.Serializable;


@Entity
@Table(name = "gen_usuario", schema = "informix", catalog = "sicu")
@NamedQueries({
    @NamedQuery(name = "GenUsuario.findAll", query = "SELECT u FROM GenUsuario u"),
    @NamedQuery(name = "GenUsuario.findByLogin", query = "SELECT u FROM GenUsuario u WHERE u.usuarioLogin = :usuarioLogin")
})
public class GenUsuario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "usuario_login", unique = true, nullable = false)
    private String usuarioLogin;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "apellidos", nullable = false)
    private String apellidos;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cliente", nullable = false)
    private GenCliente cliente;

    @Column(name = "estado", nullable = false)
    private char estado;

    @Column(name = "correo", nullable = false)
    private String correo;

    @Column(name = "contacto")
    private String contacto;

    @Column(name = "documento")
    private String documento;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_aplicacion") // <--- Debe ser id_aplicacion, igual que en el SQL
    private GenAplicacion aplicacion;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getUsuarioLogin() {
		return usuarioLogin;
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

	public GenCliente getCliente() {
		return cliente;
	}

	public void setCliente(GenCliente cliente) {
		this.cliente = cliente;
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

	public GenAplicacion getAplicacion() {
		return aplicacion;
	}

	public void setAplicacion(GenAplicacion aplicacion) {
		this.aplicacion = aplicacion;
	}
    
    

}
