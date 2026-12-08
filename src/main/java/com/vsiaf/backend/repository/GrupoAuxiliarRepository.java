package com.vsiaf.backend.repository;

import com.vsiaf.backend.entity.GrupoAuxiliar;
import com.vsiaf.backend.entity.GrupoAuxiliarId;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GrupoAuxiliarRepository
        extends JpaRepository<GrupoAuxiliar, GrupoAuxiliarId> {

    List<GrupoAuxiliar>
        findByCodContOrderByCodAuxAsc(Integer codCont);

    List<GrupoAuxiliar>
        findByEntidadAndUnidadAndCodContOrderByCodAuxAsc(
            String entidad,
            String unidad,
            Integer codCont
        );
}