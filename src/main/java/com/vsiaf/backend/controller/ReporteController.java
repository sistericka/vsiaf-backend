package com.vsiaf.backend.controller;

import com.vsiaf.backend.dto.ReporteFiltroDTO;
import com.vsiaf.backend.entity.ActivoFijo;
import com.vsiaf.backend.entity.Reporte;
import com.vsiaf.backend.service.ReporteService;

import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reportes")
@Tag(
    name = "Generar Reportes",
    description = "Reportes a medida del sistema VSIAF"
)
public class ReporteController {

    private final ReporteService service;

    public ReporteController(ReporteService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar catalogo de reportes")
    public List<Reporte> listar() {

        return service.listar();
    }

    @GetMapping("/modulo/{modulo}")
    @Operation(summary = "Consultar reportes por modulo")
    public List<Reporte> listarPorModulo(
            @PathVariable String modulo) {

        return service.listarPorModulo(modulo);
    }

    @GetMapping("/{reportName}/{modType}")
    @Operation(summary = "Consultar reporte especifico")
    public Reporte obtener(
            @PathVariable String reportName,
            @PathVariable String modType) {

        return service.obtener(
            reportName, modType
        );
    }

    @PostMapping("/generar")
    @Operation(summary = "Generar inventario con filtros")
    public List<ActivoFijo> generar(
            @RequestBody ReporteFiltroDTO filtro) {

        return service.generar(filtro);
    }

    @PostMapping("/resumen")
    @Operation(summary = "Generar resumen de activos fijos")
    public Map<String, Object> resumen(
            @RequestBody ReporteFiltroDTO filtro) {

        return service.resumen(filtro);
    }
}