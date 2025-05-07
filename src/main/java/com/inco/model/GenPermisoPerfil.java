package com.inco.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "gen_permiso_perfil", schema = "informix", catalog = "sicu")
public class GenPermisoPerfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_perfil", nullable = false)
    private Integer idPerfil;

    @Column(name = "id_aplicacion", nullable = false)
    private Integer idAplicacion;

    @Column(name = "permiso_codigo", nullable = false)
    private String permisoCodigo;

    // Getters y Setters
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

    public Integer getIdAplicacion() {
        return idAplicacion;
    }

    public void setIdAplicacion(Integer idAplicacion) {
        this.idAplicacion = idAplicacion;
    }

    public String getPermisoCodigo() {
        return permisoCodigo;
    }

    public void setPermisoCodigo(String permisoCodigo) {
        this.permisoCodigo = permisoCodigo;
    }
}
