package com.vsiaf.backend.repository;

import com.vsiaf.backend.entity.Unidad;
import com.vsiaf.backend.entity.UnidadId;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UnidadRepository
        extends JpaRepository<Unidad, UnidadId> {

    List<Unidad> findByEntidadOrderByUnidadAsc(
        String entidad
    );

    List<Unidad> findByEstadoUniOrderByUnidadAsc(
        Integer estadoUni
    );
}