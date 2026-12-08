package com.vsiaf.backend.service;

import com.vsiaf.backend.entity.ActivoFijo;
import com.vsiaf.backend.repository.ActivoFijoRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ActivoFijoService {

    private final ActivoFijoRepository repository;

    public ActivoFijoService(ActivoFijoRepository repository) {
        this.repository = repository;
    }

    // LISTAR TODOS LOS ACTIVOS FIJOS

    public List<ActivoFijo> listar() {
        return repository.findAll();
    }

    // CONSULTAR POR CODIGO

    public ActivoFijo obtener(String codigo) {

        return repository.findById(codigo)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Activo fijo no encontrado: " + codigo
                    )
                );
    }

    // REGISTRAR NUEVO ACTIVO FIJO

    @Transactional
    public ActivoFijo registrar(ActivoFijo activo) {

        if (activo.getCodigo() == null ||
            activo.getCodigo().isBlank()) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El codigo del activo fijo es obligatorio"
            );
        }

        if (repository.existsById(activo.getCodigo())) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "El codigo del activo fijo ya existe"
            );
        }

        return repository.save(activo);
    }

    // MODIFICAR ACTIVO FIJO

    @Transactional
    public ActivoFijo modificar(
            String codigo,
            ActivoFijo datos) {

        ActivoFijo activo = obtener(codigo);

        activo.setUnidad(datos.getUnidad());
        activo.setEntidad(datos.getEntidad());
        activo.setCodCont(datos.getCodCont());
        activo.setCodAux(datos.getCodAux());
        activo.setVidaUtil(datos.getVidaUtil());
        activo.setDescrip(datos.getDescrip());
        activo.setCosto(datos.getCosto());
        activo.setDepAcu(datos.getDepAcu());
        activo.setMes(datos.getMes());
        activo.setAno(datos.getAno());
        activo.setBRev(datos.getBRev());
        activo.setDia(datos.getDia());
        activo.setCodOfic(datos.getCodOfic());
        activo.setCodResp(datos.getCodResp());
        activo.setObserv(datos.getObserv());
        activo.setDiaAnt(datos.getDiaAnt());
        activo.setMesAnt(datos.getMesAnt());
        activo.setAnoAnt(datos.getAnoAnt());
        activo.setVutAnt(datos.getVutAnt());
        activo.setCostoAnt(datos.getCostoAnt());
        activo.setBandUfv(datos.getBandUfv());
        activo.setCodEstado(datos.getCodEstado());
        activo.setCodRube(datos.getCodRube());
        activo.setNroConv(datos.getNroConv());
        activo.setOrgFin(datos.getOrgFin());
        activo.setFeult(datos.getFeult());
        activo.setUsuar(datos.getUsuar());
        activo.setApiEstado(datos.getApiEstado());
        activo.setCodigoSec(datos.getCodigoSec());
        activo.setBanderas(datos.getBanderas());
        activo.setFecMod(datos.getFecMod());
        activo.setUsuMod(datos.getUsuMod());

        return repository.save(activo);
    }

    // ACTIVAR O INACTIVAR ACTIVO FIJO

    @Transactional
    public ActivoFijo cambiarEstado(
            String codigo,
            Integer estado) {

        ActivoFijo activo = obtener(codigo);

        activo.setApiEstado(estado);

        return repository.save(activo);
    }
}