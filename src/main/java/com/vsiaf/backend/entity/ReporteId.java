package com.vsiaf.backend.entity;

import java.io.Serializable;
import java.util.Objects;

public class ReporteId implements Serializable {

    private String reportName;
    private String modType;

    public ReporteId() {
    }

    public ReporteId(String reportName, String modType) {
        this.reportName = reportName;
        this.modType = modType;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public String getModType() {
        return modType;
    }

    public void setModType(String modType) {
        this.modType = modType;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof ReporteId)) {
            return false;
        }

        ReporteId id = (ReporteId) o;

        return Objects.equals(reportName, id.reportName)
            && Objects.equals(modType, id.modType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reportName, modType);
    }
}