package com.vsiaf.backend.service;

import com.vsiaf.backend.entity.Oficina;
import com.vsiaf.backend.repository.OficinaRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class OficinaService {

    private final OficinaRepository repository;

    public OficinaService(OficinaRepository repository) {
        this.repository = repository;
    }

    // Listar oficinas
    public List<Oficina> listar() {
        return repository.findAll();
    }

    // Buscar oficina por codigo
    public Oficina obtener(Integer codigo) {
        return repository.findById(codigo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Oficina no encontrada"));
    }

    // Registrar nueva oficina
    public Oficina registrar(Oficina oficina) {

        if (oficina.getCodOfic() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El codigo de oficina es obligatorio");
        }

        if (repository.existsById(oficina.getCodOfic())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El codigo de oficina ya existe");
        }

        if (oficina.getNomOfic() == null
                || oficina.getNomOfic().isBlank()
                || oficina.getNomOfic().length() > 65) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nombre de oficina invalido");
        }

        oficina.setFeult(LocalDate.now());
        oficina.setApiEstado(1);

        return repository.save(oficina);
    }

    // Modificar oficina
    public Oficina modificar(Integer codigo, Oficina datos) {

        Oficina oficina = obtener(codigo);

        if (datos.getNomOfic() == null
                || datos.getNomOfic().isBlank()
                || datos.getNomOfic().length() > 65) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nombre de oficina invalido");
        }

        oficina.setNomOfic(datos.getNomOfic());
        oficina.setObserv(datos.getObserv());
        oficina.setFeult(LocalDate.now());

        return repository.save(oficina);
    }

    // Activar o inactivar oficina
    public Oficina cambiarEstado(Integer codigo, Integer estado) {

        if (estado == null || (estado != 0 && estado != 1)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El estado debe ser 0 o 1");
        }

        Oficina oficina = obtener(codigo);

        oficina.setApiEstado(estado);
        oficina.setFeult(LocalDate.now());

        return repository.save(oficina);
    }
}
