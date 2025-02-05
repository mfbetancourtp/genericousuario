package com.inco.model;

import java.io.Serializable;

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
 * The persistent class for the gen_perfil_usuario database table.
 */
@Entity
@Table(name = "gen_perfil_usuario", schema = "informix", catalog = "sicu")
public class GenPerfilUsuario implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gen_perfil_usuario_seq_generator")
    @SequenceGenerator(name = "gen_perfil_usuario_seq_generator", sequenceName = "gen_perfil_usuario_seq", allocationSize = 1)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_perfil", referencedColumnName = "id", nullable = false)
    private GenPerfil perfil;

    @ManyToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id", nullable = false)
    private GenUsuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_aplicacion", referencedColumnName = "id", nullable = false)
    private GenAplicacion aplicacion;

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public GenPerfil getPerfil() {
        return perfil;
    }

    public void setPerfil(GenPerfil perfil) {
        this.perfil = perfil;
    }

    public GenUsuario getUsuario() {
        return usuario;
    }

    public void setUsuario(GenUsuario usuario) {
        this.usuario = usuario;
    }

    public GenAplicacion getAplicacion() {
        return aplicacion;
    }

    public void setAplicacion(GenAplicacion aplicacion) {
        this.aplicacion = aplicacion;
    }

    @Override
    public String toString() {
        return "GenPerfilUsuario [id=" + id + ", perfil=" + perfil + ", usuario=" + usuario + ", aplicacion=" + aplicacion + "]";
    }
}