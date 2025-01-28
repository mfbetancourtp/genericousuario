package com.inco.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
 * The persistent class for the gen_cliente database table.
 * 
 */
@Entity
@Table(name = "gen_cliente", schema = "informix", catalog = "sicu")
@NamedQueries({
    @NamedQuery(name = "GenCliente.findAll", query = "SELECT g FROM GenCliente g"),
    @NamedQuery(name = "GenCliente.findByCodigoAndSucursal", query = "SELECT g FROM GenCliente g WHERE g.codigo = ?1 AND g.sucursal = ?2")
})
public class GenCliente implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name = "gen_cliente_seq_generator", sequenceName = "gen_cliente_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_cliente_seq_generator")
    private int id;

    @Column(nullable = false, length = 60)
    private String nombre;

    @Column(nullable = false)
    private short codigo;

    @Column(nullable = false)
    private short sucursal;

    @Column(nullable = false, length = 1)
    private char tipo;

    @Column(nullable = false, length = 1)
    private char estado;

    // Many-to-One relationship with Entid4114
    @ManyToOne
    @JoinColumn(name = "codigo", referencedColumnName = "codigo", insertable = false, updatable = false)
    @JoinColumn(name = "sucursal", referencedColumnName = "sucursal", insertable = false, updatable = false)
    private Entid4114 entid4114;

    public GenCliente() {
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public short getCodigo() {
        return this.codigo;
    }

    public void setCodigo(short codigo) {
        this.codigo = codigo;
    }

    public short getSucursal() {
        return this.sucursal;
    }

    public void setSucursal(short sucursal) {
        this.sucursal = sucursal;
    }

    public char getTipo() {
        return this.tipo;
    }

    public void setTipo(char tipo) {
        this.tipo = tipo;
    }

    public char getEstado() {
        return this.estado;
    }

    public void setEstado(char estado) {
        this.estado = estado;
    }

    public Entid4114 getEntid4114() {
        return this.entid4114;
    }

    public void setEntid4114(Entid4114 entid4114) {
        this.entid4114 = entid4114;
    }

    @Override
    public String toString() {
        return "GenCliente{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", codigo=" + codigo +
                ", sucursal=" + sucursal +
                ", tipo=" + tipo +
                ", estado=" + estado +
                '}';
    }
}
