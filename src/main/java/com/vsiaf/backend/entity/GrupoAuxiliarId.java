package com.vsiaf.backend.entity;

import java.io.Serializable;
import java.util.Objects;

public class GrupoAuxiliarId implements Serializable {

    private String entidad;
    private String unidad;
    private Integer codCont;
    private Integer codAux;

    public GrupoAuxiliarId() {
    }

    public GrupoAuxiliarId(
            String entidad,
            String unidad,
            Integer codCont,
            Integer codAux) {

        this.entidad = entidad;
        this.unidad = unidad;
        this.codCont = codCont;
        this.codAux = codAux;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof GrupoAuxiliarId)) {
            return false;
        }

        GrupoAuxiliarId id = (GrupoAuxiliarId) o;

        return Objects.equals(entidad, id.entidad)
            && Objects.equals(unidad, id.unidad)
            && Objects.equals(codCont, id.codCont)
            && Objects.equals(codAux, id.codAux);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            entidad, unidad, codCont, codAux
        );
    }
}