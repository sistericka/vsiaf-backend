package com.vsiaf.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "auxiliar")
@IdClass(GrupoAuxiliarId.class)
public class GrupoAuxiliar {

    @Id
    @Column(name = "entidad", length = 4)
    private String entidad;

    @Id
    @Column(name = "unidad", length = 5)
    private String unidad;

    @Id
    @Column(name = "codcont")
    private Integer codCont;

    @Id
    @Column(name = "codaux")
    private Integer codAux;

    @Column(name = "nomaux", length = 50)
    private String nomAux;

    @Column(name = "observ", columnDefinition = "TEXT")
    private String observ;

    @Column(name = "feult")
    private LocalDate feult;

    @Column(name = "usuar", length = 8)
    private String usuar;

    public GrupoAuxiliar() {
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

    public Integer getCodCont() {
        return codCont;
    }

    public void setCodCont(Integer codCont) {
        this.codCont = codCont;
    }

    public Integer getCodAux() {
        return codAux;
    }

    public void setCodAux(Integer codAux) {
        this.codAux = codAux;
    }

    public String getNomAux() {
        return nomAux;
    }

    public void setNomAux(String nomAux) {
        this.nomAux = nomAux;
    }

    public String getObserv() {
        return observ;
    }

    public void setObserv(String observ) {
        this.observ = observ;
    }

    public LocalDate getFeult() {
        return feult;
    }

    public void setFeult(LocalDate feult) {
        this.feult = feult;
    }

    public String getUsuar() {
        return usuar;
    }

    public void setUsuar(String usuar) {
        this.usuar = usuar;
    }
}