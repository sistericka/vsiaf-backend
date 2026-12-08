package com.vsiaf.backend.controller;

import com.vsiaf.backend.entity.GrupoAuxiliar;
import com.vsiaf.backend.service.GrupoAuxiliarService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/grupos-auxiliares")
@Tag(
    name = "Grupos Auxiliares",
    description = "Administracion de auxiliares del VSIAF"
)
public class GrupoAuxiliarController {

    private final GrupoAuxiliarService service;

    public GrupoAuxiliarController(
            GrupoAuxiliarService service) {

        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar todos los auxiliares")
    public List<GrupoAuxiliar> listar() {

        return service.listar();
    }

    @GetMapping("/grupo/{codCont}")
    @Operation(summary = "Listar auxiliares por grupo contable")
    public List<GrupoAuxiliar> listarPorGrupo(
            @PathVariable Integer codCont) {

        return service.listarPorGrupo(codCont);
    }

    @GetMapping("/unidad/{entidad}/{unidad}/{codCont}")
    @Operation(summary = "Listar auxiliares de una unidad")
    public List<GrupoAuxiliar> listarPorUnidad(
            @PathVariable String entidad,
            @PathVariable String unidad,
            @PathVariable Integer codCont) {

        return service.listarPorUnidad(
            entidad, unidad, codCont
        );
    }

    @GetMapping("/{entidad}/{unidad}/{codCont}/{codAux}")
    @Operation(summary = "Consultar auxiliar")
    public GrupoAuxiliar obtener(
            @PathVariable String entidad,
            @PathVariable String unidad,
            @PathVariable Integer codCont,
            @PathVariable Integer codAux) {

        return service.obtener(
            entidad, unidad, codCont, codAux
        );
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar nuevo auxiliar")
    public GrupoAuxiliar registrar(
            @RequestBody GrupoAuxiliar auxiliar) {

        return service.registrar(auxiliar);
    }

    @PutMapping("/{entidad}/{unidad}/{codCont}/{codAux}")
    @Operation(summary = "Modificar auxiliar")
    public GrupoAuxiliar modificar(
            @PathVariable String entidad,
            @PathVariable String unidad,
            @PathVariable Integer codCont,
            @PathVariable Integer codAux,
            @RequestBody GrupoAuxiliar auxiliar) {

        return service.modificar(
            entidad, unidad, codCont, codAux, auxiliar
        );
    }

    @DeleteMapping("/{entidad}/{unidad}/{codCont}/{codAux}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar auxiliar")
    public void eliminar(
            @PathVariable String entidad,
            @PathVariable String unidad,
            @PathVariable Integer codCont,
            @PathVariable Integer codAux) {

        service.eliminar(
            entidad, unidad, codCont, codAux
        );
    }
}