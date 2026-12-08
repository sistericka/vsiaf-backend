package com.vsiaf.backend.repository;

import com.vsiaf.backend.entity.GrupoContable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrupoContableRepository
        extends JpaRepository<GrupoContable, Integer> {

}