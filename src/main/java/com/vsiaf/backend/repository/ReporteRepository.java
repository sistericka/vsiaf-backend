package com.vsiaf.backend.repository;

import com.vsiaf.backend.entity.Reporte;
import com.vsiaf.backend.entity.ReporteId;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReporteRepository
        extends JpaRepository<Reporte, ReporteId> {

    List<Reporte> findByModTypeOrderByReportNameAsc(
        String modType
    );
}