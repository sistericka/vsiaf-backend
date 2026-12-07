package com.vsiaf.backend.service;

import com.vsiaf.backend.entity.ActivoFijo;
import com.vsiaf.backend.repository.ActivoFijoRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class ActivoFijoService {

    private final ActivoFijoRepository repository;

    public ActivoFijoService(ActivoFijoRepository repository) {
        this.repository = repository;
    }

    // Listar activos fijos
    public List<ActivoFijo> listar() {
        return repository.findAll();
    }

    // Buscar activo por codigo
    public ActivoFijo obtener(String codigo) {

        return repository.findById(codigo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Activo fijo no encontrado"));
    }

    // Registrar nuevo activo fijo
    public ActivoFijo registrar(ActivoFijo activo) {

        if (activo.getCodigo() == null
                || activo.getCodigo().isBlank()
                || activo.getCodigo().length() > 15) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Codigo de activo invalido");
        }

        if (repository.existsById(activo.getCodigo())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El activo fijo ya existe");
        }

        activo.setFeult(LocalDate.now());
        activo.setApiEstado(1);

        return repository.save(activo);
    }

    // Modificar activo fijo
    public ActivoFijo modificar(String codigo, ActivoFijo datos) {

        ActivoFijo activo = obtener(codigo);

        activo.setCodCont(datos.getCodCont());
        activo.setCodAux(datos.getCodAux());
        activo.setVidaUtil(datos.getVidaUtil());
        activo.setDescrip(datos.getDescrip());
        activo.setCosto(datos.getCosto());
        activo.setDepAcu(datos.getDepAcu());
        activo.setDia(datos.getDia());
        activo.setMes(datos.getMes());
        activo.setAno(datos.getAno());
        activo.setBRev(datos.getBRev());
        activo.setCodOfic(datos.getCodOfic());
        activo.setCodResp(datos.getCodResp());
        activo.setObserv(datos.getObserv());
        activo.setCodEstado(datos.getCodEstado());
        activo.setCodRube(datos.getCodRube());
        activo.setNroConv(datos.getNroConv());
        activo.setOrgFin(datos.getOrgFin());
        activo.setBandUfv(datos.getBandUfv());
        activo.setCodigoSec(datos.getCodigoSec());
        activo.setFecMod(LocalDate.now());
        activo.setUsuMod(datos.getUsuMod());

        return repository.save(activo);
    }

    // Activar o inactivar activo fijo
    public ActivoFijo cambiarEstado(String codigo, Integer estado) {

        if (estado == null || (estado != 0 && estado != 1)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El estado debe ser 0 o 1");
        }

        ActivoFijo activo = obtener(codigo);

        activo.setApiEstado(estado);
        activo.setFecMod(LocalDate.now());

        return repository.save(activo);
    }
}