package com.vsiaf.backend.controller;

import com.vsiaf.backend.entity.Oficina;
import com.vsiaf.backend.service.OficinaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/oficinas")
@Tag(
    name = "Oficinas",
    description = "Administracion de oficinas del VSIAF"
)
public class OficinaController {

    private final OficinaService service;

    public OficinaController(OficinaService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar todas las oficinas")
    public List<Oficina> listar() {
        return service.listar();
    }

    @GetMapping("/{codOfic}")
    @Operation(summary = "Consultar oficina por CODOFIC")
    public Oficina obtener(
            @PathVariable Integer codOfic) {

        return service.obtener(codOfic);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar nueva oficina")
    public Oficina registrar(
            @RequestBody Oficina oficina) {

        return service.registrar(oficina);
    }

    @PutMapping("/{codOfic}")
    @Operation(summary = "Modificar oficina")
    public Oficina modificar(
            @PathVariable Integer codOfic,
            @RequestBody Oficina oficina) {

        return service.modificar(codOfic, oficina);
    }

    @PatchMapping("/{codOfic}/estado")
    @Operation(summary = "Activar o inactivar oficina")
    public Oficina cambiarEstado(
            @PathVariable Integer codOfic,
            @RequestParam Integer estado) {

        return service.cambiarEstado(codOfic, estado);
    }
}