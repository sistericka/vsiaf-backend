package com.vsiaf.backend.controller;

import com.vsiaf.backend.entity.ActivoFijo;
import com.vsiaf.backend.service.ActivoFijoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activos-fijos")
@Tag(
    name = "Activos Fijos",
    description = "Administracion de activos fijos del VSIAF"
)
public class ActivoFijoController {

    private final ActivoFijoService service;

    public ActivoFijoController(ActivoFijoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar todos los activos fijos")
    public List<ActivoFijo> listar() {
        return service.listar();
    }

    @GetMapping("/{codigo}")
    @Operation(summary = "Consultar activo fijo por codigo")
    public ActivoFijo obtener(
            @PathVariable String codigo) {

        return service.obtener(codigo);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar nuevo activo fijo")
    public ActivoFijo registrar(
            @RequestBody ActivoFijo activo) {

        return service.registrar(activo);
    }

    @PutMapping("/{codigo}")
    @Operation(summary = "Modificar activo fijo")
    public ActivoFijo modificar(
            @PathVariable String codigo,
            @RequestBody ActivoFijo activo) {

        return service.modificar(codigo, activo);
    }

    @PatchMapping("/{codigo}/estado")
    @Operation(summary = "Activar o inactivar activo fijo")
    public ActivoFijo cambiarEstado(
            @PathVariable String codigo,
            @RequestParam Integer estado) {

        return service.cambiarEstado(codigo, estado);
    }
}