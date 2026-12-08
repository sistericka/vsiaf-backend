package com.vsiaf.backend.controller;

import com.vsiaf.backend.entity.Unidad;
import com.vsiaf.backend.service.UnidadService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/unidades")
@Tag(
    name = "Administrar Unidad",
    description = "Administracion de unidades administrativas del VSIAF"
)
public class UnidadController {

    private final UnidadService service;

    public UnidadController(UnidadService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar unidades administrativas")
    public List<Unidad> listar() {

        return service.listar();
    }

    @GetMapping("/activas")
    @Operation(summary = "Listar unidades activas")
    public List<Unidad> listarActivas() {

        return service.listarActivas();
    }

    @GetMapping("/entidad/{entidad}")
    @Operation(summary = "Listar unidades por entidad")
    public List<Unidad> listarPorEntidad(
            @PathVariable String entidad) {

        return service.listarPorEntidad(entidad);
    }

    @GetMapping("/{entidad}/{unidad}")
    @Operation(summary = "Consultar unidad administrativa")
    public Unidad obtener(
            @PathVariable String entidad,
            @PathVariable String unidad) {

        return service.obtener(entidad, unidad);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar nueva unidad")
    public Unidad registrar(
            @RequestBody Unidad datos) {

        return service.registrar(datos);
    }

    @PutMapping("/{entidad}/{unidad}")
    @Operation(summary = "Modificar unidad administrativa")
    public Unidad modificar(
            @PathVariable String entidad,
            @PathVariable String unidad,
            @RequestBody Unidad datos) {

        return service.modificar(
            entidad, unidad, datos
        );
    }

    @PatchMapping("/{entidad}/{unidad}/estado")
    @Operation(summary = "Activar o inactivar unidad")
    public Unidad cambiarEstado(
            @PathVariable String entidad,
            @PathVariable String unidad,
            @RequestParam Integer estado) {

        return service.cambiarEstado(
            entidad, unidad, estado
        );
    }

    @DeleteMapping("/{entidad}/{unidad}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar unidad administrativa")
    public void eliminar(
            @PathVariable String entidad,
            @PathVariable String unidad) {

        service.eliminar(entidad, unidad);
    }
}