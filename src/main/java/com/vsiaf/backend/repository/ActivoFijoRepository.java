package com.vsiaf.backend.repository;

import com.vsiaf.backend.entity.ActivoFijo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivoFijoRepository
        extends JpaRepository<ActivoFijo, String>,
                JpaSpecificationExecutor<ActivoFijo> {

}