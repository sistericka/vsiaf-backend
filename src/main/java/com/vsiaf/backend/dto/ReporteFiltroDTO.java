package com.vsiaf.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ReporteFiltroDTO {

    private String entidad;
    private String unidad;
    private Integer codCont;
    private Integer codAux;
    private String codigo;
    private Integer codOfic;
    private Integer codResp;
    private Integer anioInicial;
    private Integer anioFinal;
    private Boolean consolidado;
    private LocalDate fechaCalculo;
    private BigDecimal ufv;

    public ReporteFiltroDTO() {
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

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Integer getCodOfic() {
        return codOfic;
    }

    public void setCodOfic(Integer codOfic) {
        this.codOfic = codOfic;
    }

    public Integer getCodResp() {
        return codResp;
    }

    public void setCodResp(Integer codResp) {
        this.codResp = codResp;
    }

    public Integer getAnioInicial() {
        return anioInicial;
    }

    public void setAnioInicial(Integer anioInicial) {
        this.anioInicial = anioInicial;
    }

    public Integer getAnioFinal() {
        return anioFinal;
    }

    public void setAnioFinal(Integer anioFinal) {
        this.anioFinal = anioFinal;
    }

    public Boolean getConsolidado() {
        return consolidado;
    }

    public void setConsolidado(Boolean consolidado) {
        this.consolidado = consolidado;
    }

    public LocalDate getFechaCalculo() {
        return fechaCalculo;
    }

    public void setFechaCalculo(LocalDate fechaCalculo) {
        this.fechaCalculo = fechaCalculo;
    }

    public BigDecimal getUfv() {
        return ufv;
    }

    public void setUfv(BigDecimal ufv) {
        this.ufv = ufv;
    }
}