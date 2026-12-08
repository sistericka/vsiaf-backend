package com.vsiaf.backend.service;

import com.vsiaf.backend.entity.GrupoContable;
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
public class GrupoContableService {

    private final GrupoContableRepository repository;

    public GrupoContableService(
            GrupoContableRepository repository) {
        this.repository = repository;
    }

    // LISTAR GRUPOS CONTABLES
    public List<GrupoContable> listar() {
        return repository.findAll(
                Sort.by("codCont").ascending()
        );
    }

    // BUSCAR POR CODIGO
    public GrupoContable obtener(Integer codigo) {
        return repository.findById(codigo)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Grupo contable no encontrado"
                    )
                );
    }

    // VALIDAR DATOS
    private void validar(GrupoContable grupo) {

        if (grupo.getNombre() == null ||
                grupo.getNombre().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El nombre es obligatorio"
            );
        }

        if (grupo.getNombre().length() > 50) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El nombre admite hasta 50 caracteres"
            );
        }

        if (grupo.getVidaUtil() == null ||
                grupo.getVidaUtil() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La vida util debe ser mayor o igual a cero"
            );
        }
    }

    // REGISTRAR NUEVO GRUPO
    @Transactional
    public GrupoContable registrar(GrupoContable grupo) {

        validar(grupo);

        if (grupo.getCodCont() == null ||
                grupo.getCodCont() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debe ingresar un codigo valido"
            );
        }

        if (repository.existsById(grupo.getCodCont())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El codigo contable ya existe"
            );
        }

        grupo.setFeult(LocalDate.now());

        return repository.save(grupo);
    }

    // MODIFICAR GRUPO CONTABLE
    @Transactional
    public GrupoContable modificar(
            Integer codigo,
            GrupoContable datos) {

        validar(datos);

        GrupoContable grupo = obtener(codigo);

        grupo.setNombre(datos.getNombre());
        grupo.setVidaUtil(datos.getVidaUtil());
        grupo.setObserv(datos.getObserv());
        grupo.setDepreciar(datos.getDepreciar());
        grupo.setActualizar(datos.getActualizar());
        grupo.setUsuar(datos.getUsuar());
        grupo.setFeult(LocalDate.now());

        return repository.save(grupo);
    }

    // ELIMINAR GRUPO CONTABLE
    @Transactional
    public void eliminar(Integer codigo) {

        GrupoContable grupo = obtener(codigo);

        try {
            repository.delete(grupo);
            repository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El grupo tiene registros relacionados"
            );
        }
    }
}