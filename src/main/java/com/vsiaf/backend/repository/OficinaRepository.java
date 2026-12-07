package com.vsiaf.backend.repository;

import com.vsiaf.backend.entity.Oficina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OficinaRepository
        extends JpaRepository<Oficina, Integer> {

}