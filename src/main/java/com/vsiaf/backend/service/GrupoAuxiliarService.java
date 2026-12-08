package com.vsiaf.backend.service;

import com.vsiaf.backend.entity.GrupoAuxiliar;
import com.vsiaf.backend.entity.GrupoAuxiliarId;
import com.vsiaf.backend.repository.GrupoAuxiliarRepository;
import com.vsiaf.backend.repository.GrupoContableRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.dao.DataIntegrityViolationException;

import java.time.LocalDate;
import java.util.List;

@Service
public class GrupoAuxiliarService {

    private final GrupoAuxiliarRepository repository;
    private final GrupoContableRepository grupoRepository;

    public GrupoAuxiliarService(
            GrupoAuxiliarRepository repository,
            GrupoContableRepository grupoRepository) {

        this.repository = repository;
        this.grupoRepository = grupoRepository;
    }

    // LISTAR TODOS LOS AUXILIARES
    public List<GrupoAuxiliar> listar() {

        return repository.findAll(
            Sort.by("entidad", "unidad", "codCont", "codAux")
        );
    }

    // LISTAR AUXILIARES POR GRUPO CONTABLE
    public List<GrupoAuxiliar> listarPorGrupo(
            Integer codCont) {

        return repository
            .findByCodContOrderByCodAuxAsc(codCont);
    }

    // LISTAR POR ENTIDAD, UNIDAD Y GRUPO
    public List<GrupoAuxiliar> listarPorUnidad(
            String entidad,
            String unidad,
            Integer codCont) {

        return repository
            .findByEntidadAndUnidadAndCodContOrderByCodAuxAsc(
                entidad, unidad, codCont
            );
    }

    // CONSULTAR AUXILIAR
    public GrupoAuxiliar obtener(
            String entidad,
            String unidad,
            Integer codCont,
            Integer codAux) {

        GrupoAuxiliarId id = new GrupoAuxiliarId(
            entidad, unidad, codCont, codAux
        );

        return repository.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Auxiliar no encontrado"
                )
            );
    }

    // VALIDAR NOMBRE
    private void validarNombre(GrupoAuxiliar auxiliar) {

        if (auxiliar.getNomAux() == null ||
                auxiliar.getNomAux().isBlank()) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El nombre del auxiliar es obligatorio"
            );
        }

        if (auxiliar.getNomAux().length() > 50) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El nombre admite hasta 50 caracteres"
            );
        }
    }

    // REGISTRAR NUEVO AUXILIAR
    @Transactional
    public GrupoAuxiliar registrar(
            GrupoAuxiliar auxiliar) {

        validarNombre(auxiliar);

        if (auxiliar.getEntidad() == null ||
                auxiliar.getEntidad().isBlank() ||
                auxiliar.getEntidad().length() > 4 ||
                auxiliar.getUnidad() == null ||
                auxiliar.getUnidad().isBlank() ||
                auxiliar.getUnidad().length() > 5 ||
                auxiliar.getCodCont() == null ||
                auxiliar.getCodAux() == null ||
                auxiliar.getCodAux() <= 0) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Los datos del identificador son invalidos"
            );
        }

        if (!grupoRepository.existsById(
                auxiliar.getCodCont())) {

            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "El grupo contable no existe"
            );
        }

        GrupoAuxiliarId id = new GrupoAuxiliarId(
            auxiliar.getEntidad(),
            auxiliar.getUnidad(),
            auxiliar.getCodCont(),
            auxiliar.getCodAux()
        );

        if (repository.existsById(id)) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "El codigo auxiliar ya existe"
            );
        }

        auxiliar.setFeult(LocalDate.now());

        try {
            return repository.saveAndFlush(auxiliar);

        } catch (DataIntegrityViolationException e) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Verifique la unidad administrativa y los datos"
            );
        }
    }

    // MODIFICAR AUXILIAR
    @Transactional
    public GrupoAuxiliar modificar(
            String entidad,
            String unidad,
            Integer codCont,
            Integer codAux,
            GrupoAuxiliar datos) {

        validarNombre(datos);

        GrupoAuxiliar auxiliar = obtener(
            entidad, unidad, codCont, codAux
        );

        auxiliar.setNomAux(datos.getNomAux());
        auxiliar.setObserv(datos.getObserv());
        auxiliar.setUsuar(datos.getUsuar());
        auxiliar.setFeult(LocalDate.now());

        return repository.save(auxiliar);
    }

    // ELIMINAR AUXILIAR
    @Transactional
    public void eliminar(
            String entidad,
            String unidad,
            Integer codCont,
            Integer codAux) {

        GrupoAuxiliar auxiliar = obtener(
            entidad, unidad, codCont, codAux
        );

        try {

            repository.delete(auxiliar);
            repository.flush();

        } catch (DataIntegrityViolationException e) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "El auxiliar tiene registros relacionados"
            );
        }
    }
}