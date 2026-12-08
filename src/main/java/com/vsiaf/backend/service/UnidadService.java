package com.vsiaf.backend.service;

import com.vsiaf.backend.entity.Unidad;
import com.vsiaf.backend.entity.UnidadId;
import com.vsiaf.backend.repository.UnidadRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;

@Service
public class UnidadService {

    private final UnidadRepository repository;

    public UnidadService(UnidadRepository repository) {
        this.repository = repository;
    }

    // LISTAR TODAS LAS UNIDADES
    public List<Unidad> listar() {

        return repository.findAll(
            Sort.by("entidad", "unidad").ascending()
        );
    }

    // LISTAR UNIDADES POR ENTIDAD
    public List<Unidad> listarPorEntidad(String entidad) {

        return repository
            .findByEntidadOrderByUnidadAsc(entidad);
    }

    // LISTAR UNIDADES ACTIVAS
    public List<Unidad> listarActivas() {

        return repository
            .findByEstadoUniOrderByUnidadAsc(1);
    }

    // CONSULTAR UNIDAD
    public Unidad obtener(
            String entidad,
            String unidad) {

        UnidadId id = new UnidadId(entidad, unidad);

        return repository.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Unidad administrativa no encontrada"
                )
            );
    }

    // VALIDAR DATOS
    private void validar(Unidad datos) {

        if (datos.getDescrip() == null ||
                datos.getDescrip().isBlank() ||
                datos.getDescrip().length() > 120) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "La descripcion es obligatoria y admite hasta 120 caracteres"
            );
        }

        if (datos.getCiudad() == null ||
                datos.getCiudad().isBlank() ||
                datos.getCiudad().length() > 20) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "La ciudad es obligatoria y admite hasta 20 caracteres"
            );
        }

        if (datos.getEstadoUni() != null &&
                datos.getEstadoUni() != 0 &&
                datos.getEstadoUni() != 1) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El estado debe ser 0 o 1"
            );
        }
    }

    // REGISTRAR NUEVA UNIDAD
    @Transactional
    public Unidad registrar(Unidad datos) {

        validar(datos);

        if (datos.getEntidad() == null ||
                datos.getEntidad().isBlank() ||
                datos.getEntidad().length() > 4 ||
                datos.getUnidad() == null ||
                datos.getUnidad().isBlank() ||
                datos.getUnidad().length() > 5) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Entidad o codigo de unidad invalido"
            );
        }

        UnidadId id = new UnidadId(
            datos.getEntidad(),
            datos.getUnidad()
        );

        if (repository.existsById(id)) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "La unidad administrativa ya existe"
            );
        }

        if (datos.getEstadoUni() == null) {
            datos.setEstadoUni(1);
        }

        return repository.save(datos);
    }

    // MODIFICAR UNIDAD
    @Transactional
    public Unidad modificar(
            String entidad,
            String unidad,
            Unidad datos) {

        validar(datos);

        Unidad actual = obtener(entidad, unidad);

        actual.setDescrip(datos.getDescrip());
        actual.setCiudad(datos.getCiudad());

        if (datos.getEstadoUni() != null) {
            actual.setEstadoUni(datos.getEstadoUni());
        }

        return repository.save(actual);
    }

    // ACTIVAR O INACTIVAR UNIDAD
    @Transactional
    public Unidad cambiarEstado(
            String entidad,
            String unidad,
            Integer estado) {

        if (estado == null ||
                (estado != 0 && estado != 1)) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El estado debe ser 0 o 1"
            );
        }

        Unidad actual = obtener(entidad, unidad);

        actual.setEstadoUni(estado);

        return repository.save(actual);
    }

    // ELIMINAR UNIDAD
    @Transactional
    public void eliminar(
            String entidad,
            String unidad) {

        Unidad actual = obtener(entidad, unidad);

        try {

            repository.delete(actual);
            repository.flush();

        } catch (DataIntegrityViolationException e) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "La unidad tiene registros relacionados"
            );
        }
    }
}