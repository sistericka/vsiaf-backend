package com.vsiaf.backend.service;

import com.vsiaf.backend.entity.Oficina;
import com.vsiaf.backend.repository.OficinaRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OficinaService {

    private final OficinaRepository repository;

    public OficinaService(OficinaRepository repository) {
        this.repository = repository;
    }

    // LISTAR TODAS LAS OFICINAS

    public List<Oficina> listar() {
        return repository.findAll();
    }

    // CONSULTAR OFICINA POR CODIGO

    public Oficina obtener(Integer codOfic) {

        return repository.findById(codOfic)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Oficina no encontrada: " + codOfic
                    )
                );
    }

    // REGISTRAR NUEVA OFICINA

    @Transactional
    public Oficina registrar(Oficina oficina) {

        if (oficina.getNomOfic() == null ||
            oficina.getNomOfic().isBlank()) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El nombre de la oficina es obligatorio"
            );
        }

        if (oficina.getCodOfic() != null &&
            repository.existsById(oficina.getCodOfic())) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "El codigo de oficina ya existe"
            );
        }

        return repository.save(oficina);
    }

    // MODIFICAR OFICINA

    @Transactional
    public Oficina modificar(
            Integer codOfic,
            Oficina datos) {

        Oficina oficina = obtener(codOfic);

        oficina.setEntidad(datos.getEntidad());
        oficina.setUnidad(datos.getUnidad());
        oficina.setNomOfic(datos.getNomOfic());
        oficina.setObserv(datos.getObserv());
        oficina.setFeult(datos.getFeult());
        oficina.setUsuar(datos.getUsuar());
        oficina.setApiEstado(datos.getApiEstado());

        return repository.save(oficina);
    }

    // ACTIVAR O INACTIVAR OFICINA

    @Transactional
    public Oficina cambiarEstado(
            Integer codOfic,
            Integer estado) {

        Oficina oficina = obtener(codOfic);

        oficina.setApiEstado(estado);

        return repository.save(oficina);
    }
}