package com.inco.model;

import java.io.Serializable;
import java.util.Objects;

public class Entid4114Id implements Serializable {

    private Short codigo;
    private Short sucursal;

    public Entid4114Id() {
    }

    public Entid4114Id(Short codigo, Short sucursal) {
        this.codigo = codigo;
        this.sucursal = sucursal;
    }

    // Getters y Setters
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

    // Equals y HashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Entid4114Id that = (Entid4114Id) o;
        return Objects.equals(codigo, that.codigo) && Objects.equals(sucursal, that.sucursal);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo, sucursal);
    }
}
