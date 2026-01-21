package com.inco.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

/**
 * The persistent class for the gen_cliente database table.
 * 
 */
@Entity
@Table(name = "gen_cliente", schema = "informix", catalog = "sicu")
@NamedQueries({
    @NamedQuery(name = "GenCliente.findAll", query = "SELECT c FROM GenCliente c"),
    @NamedQuery(name = "GenCliente.findByCodigoAndSucursal", query = "SELECT c FROM GenCliente c WHERE c.codigo = :codigo AND c.sucursal = :sucursal")
})
public class GenCliente implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 60)
    private String nombre;

    @Column(name = "codigo", nullable = false)
    private Short codigo;

    @Column(name = "sucursal", nullable = false)
    private Short sucursal;

    @Column(name = "tipo", nullable = false, length = 1)
    private char tipo;

    @Column(name = "estado", nullable = false, length = 1)
    private char estado;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_aplicacion") // Debe coincidir con la columna que creaste en BD
    private GenAplicacion aplicacion;

    // Relación con Entid4114
    @ManyToOne
    @JoinColumns({
        @JoinColumn(name = "codigo", referencedColumnName = "codigo", insertable = false, updatable = false),
        @JoinColumn(name = "sucursal", referencedColumnName = "sucursal", insertable = false, updatable = false)
    })
    private Entid4114 entid4114;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Short getCodigo() {
		return codigo;
	}

	public void setCodigo(Short codigo) {
		this.codigo = codigo;
	}

	public Short getSucursal() {
		return sucursal;
	}

	public void setSucursal(Short sucursal) {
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

	public Entid4114 getEntid4114() {
		return entid4114;
	}

	public void setEntid4114(Entid4114 entid4114) {
		this.entid4114 = entid4114;
	}

	public GenAplicacion getAplicacion() {
		return aplicacion;
	}

	public void setAplicacion(GenAplicacion aplicacion) {
		this.aplicacion = aplicacion;
	}

	@Override
	public String toString() {
		return "GenCliente [id=" + id + ", nombre=" + nombre + ", codigo=" + codigo + ", sucursal=" + sucursal
				+ ", tipo=" + tipo + ", estado=" + estado + ", entid4114=" + entid4114 + "]";
	}
    

    
}