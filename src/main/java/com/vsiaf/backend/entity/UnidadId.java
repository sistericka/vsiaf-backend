package com.vsiaf.backend.entity;

import java.io.Serializable;
import java.util.Objects;

public class UnidadId implements Serializable {

    private String entidad;
    private String unidad;

    public UnidadId() {
    }

    public UnidadId(String entidad, String unidad) {
        this.entidad = entidad;
        this.unidad = unidad;
    }

    public String getEntidad() {
        return entidad;
    }

    public void setEntidad(String entidad) {
        this.entidad = entidad;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof UnidadId)) {
            return false;
        }

        UnidadId id = (UnidadId) o;

        return Objects.equals(entidad, id.entidad)
            && Objects.equals(unidad, id.unidad);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entidad, unidad);
    }
}