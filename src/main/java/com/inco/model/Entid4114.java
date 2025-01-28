package com.inco.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "entid_4114", schema = "informix", catalog = "sicu")
@IdClass(Entid4114Id.class)
public class Entid4114 implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "codigo", nullable = false)
    private Short codigo;

    @Id
    @Column(name = "sucursal", nullable = false)
    private Short sucursal;

    @Column(name = "nit", precision = 15, scale = 0)
    private BigDecimal nit;

    @Column(name = "digito")
    private Short digito;

    @Column(name = "nombre", length = 40)
    private String nombre;

    @Column(name = "direccion", length = 40)
    private String direccion;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "industria", length = 1)
    private String industria;

    @Column(name = "facturacion", length = 1)
    private String facturacion;

    @Column(name = "estado", length = 1)
    private String estado;

    @Column(name = "adq_caj", length = 1)
    private String adqCaj;

    @Column(name = "nit_cobro", precision = 15, scale = 0)
    private BigDecimal nitCobro;

    @Column(name = "carpeta_file", length = 25)
    private String carpetaFile;

    @Column(name = "proc_operativo", length = 1)
    private String procOperativo;

    @Column(name = "sigla", length = 3)
    private String sigla;

    @Column(name = "long_cta")
    private Short longCta;

// Getters and setters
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

    public BigDecimal getNit() {
        return nit;
    }

    public void setNit(BigDecimal nit) {
        this.nit = nit;
    }

    public Short getDigito() {
        return digito;
    }

    public void setDigito(Short digito) {
        this.digito = digito;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getIndustria() {
        return industria;
    }

    public void setIndustria(String industria) {
        this.industria = industria;
    }

    public String getFacturacion() {
        return facturacion;
    }

    public void setFacturacion(String facturacion) {
        this.facturacion = facturacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getAdqCaj() {
        return adqCaj;
    }

    public void setAdqCaj(String adqCaj) {
        this.adqCaj = adqCaj;
    }

    public BigDecimal getNitCobro() {
        return nitCobro;
    }

    public void setNitCobro(BigDecimal nitCobro) {
        this.nitCobro = nitCobro;
    }

    public String getCarpetaFile() {
        return carpetaFile;
    }

    public void setCarpetaFile(String carpetaFile) {
        this.carpetaFile = carpetaFile;
    }

    public String getProcOperativo() {
        return procOperativo;
    }

    public void setProcOperativo(String procOperativo) {
        this.procOperativo = procOperativo;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public Short getLongCta() {
        return longCta;
    }

    public void setLongCta(Short longCta) {
        this.longCta = longCta;
    }

    @Override
    public String toString() {
        return "Entid4114{" +
                "codigo=" + codigo +
                ", sucursal=" + sucursal +
                ", nit=" + nit +
                ", digito=" + digito +
                ", nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", industria='" + industria + '\'' +
                ", facturacion='" + facturacion + '\'' +
                ", estado='" + estado + '\'' +
                ", adqCaj='" + adqCaj + '\'' +
                ", nitCobro=" + nitCobro +
                ", carpetaFile='" + carpetaFile + '\'' +
                ", procOperativo='" + procOperativo + '\'' +
                ", sigla='" + sigla + '\'' +
                ", longCta=" + longCta +
                '}';
    }
}
