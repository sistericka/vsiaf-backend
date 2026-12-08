package com.vsiaf.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reports")
@IdClass(ReporteId.class)
public class Reporte {

    @Id
    @Column(name = "reportname", length = 8)
    private String reportName;

    @Id
    @Column(name = "modtype", length = 8)
    private String modType;

    @Column(name = "contents", length = 50)
    private String contents;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    public Reporte() {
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

    public String getContents() {
        return contents;
    }

    public void setContents(String contents) {
        this.contents = contents;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}