package com.vsiaf.backend.controller;

import com.vsiaf.backend.entity.GrupoContable;
import com.vsiaf.backend.service.GrupoContableService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/grupos-contables")
@Tag(
    name = "Grupos Contables",
    description = "Administracion de grupos contables del VSIAF"
)
public class GrupoContableController {

    private final GrupoContableService service;

    public GrupoContableController(
            GrupoContableService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar grupos contables")
    public List<GrupoContable> listar() {
        return service.listar();
    }

    @GetMapping("/{codigo}")
    @Operation(summary = "Consultar grupo contable por codigo")
    public GrupoContable obtener(
            @PathVariable Integer codigo) {
        return service.obtener(codigo);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar nuevo grupo contable")
    public GrupoContable registrar(
            @RequestBody GrupoContable grupo) {
        return service.registrar(grupo);
    }

    @PutMapping("/{codigo}")
    @Operation(summary = "Modificar grupo contable")
    public GrupoContable modificar(
            @PathVariable Integer codigo,
            @RequestBody GrupoContable grupo) {
        return service.modificar(codigo, grupo);
    }

    @DeleteMapping("/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar grupo contable")
    public void eliminar(
            @PathVariable Integer codigo) {
        service.eliminar(codigo);
    }
}