package com.vsiaf.backend.service;

import com.vsiaf.backend.dto.ReporteFiltroDTO;
import com.vsiaf.backend.entity.ActivoFijo;
import com.vsiaf.backend.entity.Reporte;
import com.vsiaf.backend.entity.ReporteId;
import com.vsiaf.backend.repository.ActivoFijoRepository;
import com.vsiaf.backend.repository.ReporteRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.domain.Sort;

import jakarta.persistence.criteria.Predicate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReporteService {

    private final ReporteRepository reporteRepository;
    private final ActivoFijoRepository activoRepository;

    public ReporteService(
            ReporteRepository reporteRepository,
            ActivoFijoRepository activoRepository) {

        this.reporteRepository = reporteRepository;
        this.activoRepository = activoRepository;
    }

    // LISTAR REPORTES
    public List<Reporte> listar() {

        return reporteRepository.findAll(
            Sort.by("modType", "reportName")
        );
    }

    // LISTAR REPORTES POR MODULO
    public List<Reporte> listarPorModulo(String modulo) {

        return reporteRepository
            .findByModTypeOrderByReportNameAsc(modulo);
    }

    // CONSULTAR REPORTE
    public Reporte obtener(
            String reportName,
            String modType) {

        ReporteId id = new ReporteId(
            reportName, modType
        );

        return reporteRepository.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Reporte no encontrado"
                )
            );
    }

    private boolean tieneTexto(String valor) {

        return valor != null
            && !valor.isBlank()
            && !valor.equals("0")
            && !valor.equalsIgnoreCase("TODOS")
            && !valor.equalsIgnoreCase("TODAS");
    }

    private boolean tieneCodigo(Integer valor) {

        return valor != null && valor > 0;
    }

    // GENERAR REPORTE CON FILTROS
    public List<ActivoFijo> generar(
            ReporteFiltroDTO filtro) {

        if (!tieneTexto(filtro.getEntidad())) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Debe seleccionar una entidad"
            );
        }

        if (!Boolean.TRUE.equals(filtro.getConsolidado())
                && !tieneTexto(filtro.getUnidad())) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Debe seleccionar una unidad"
            );
        }

        if (tieneCodigo(filtro.getAnioInicial())
                && tieneCodigo(filtro.getAnioFinal())
                && filtro.getAnioInicial()
                    > filtro.getAnioFinal()) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El anio inicial no puede ser mayor al final"
            );
        }

        if (filtro.getUfv() != null
                && filtro.getUfv().signum() <= 0) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "La UFV debe ser mayor a cero"
            );
        }

        Specification<ActivoFijo> specification =
            (root, query, cb) -> {

            List<Predicate> condiciones =
                new ArrayList<>();

            // ENTIDAD
            condiciones.add(
                cb.equal(
                    root.get("entidad"),
                    filtro.getEntidad()
                )
            );

            // UNIDAD ADMINISTRATIVA
            if (!Boolean.TRUE.equals(
                    filtro.getConsolidado())
                    && tieneTexto(filtro.getUnidad())) {

                condiciones.add(
                    cb.equal(
                        root.get("unidad"),
                        filtro.getUnidad()
                    )
                );
            }

            // GRUPO CONTABLE
            if (tieneCodigo(filtro.getCodCont())) {

                condiciones.add(
                    cb.equal(
                        root.get("codCont"),
                        filtro.getCodCont()
                    )
                );
            }

            // GRUPO AUXILIAR
            if (tieneCodigo(filtro.getCodAux())) {

                condiciones.add(
                    cb.equal(
                        root.get("codAux"),
                        filtro.getCodAux()
                    )
                );
            }

            // ACTIVO FIJO
            if (tieneTexto(filtro.getCodigo())) {

                condiciones.add(
                    cb.equal(
                        root.get("codigo"),
                        filtro.getCodigo()
                    )
                );
            }

            // OFICINA
            if (tieneCodigo(filtro.getCodOfic())) {

                condiciones.add(
                    cb.equal(
                        root.get("codOfic"),
                        filtro.getCodOfic()
                    )
                );
            }

            // RESPONSABLE
            if (tieneCodigo(filtro.getCodResp())) {

                condiciones.add(
                    cb.equal(
                        root.get("codResp"),
                        filtro.getCodResp()
                    )
                );
            }

            // ANIO INICIAL
            if (tieneCodigo(filtro.getAnioInicial())) {

                condiciones.add(
                    cb.greaterThanOrEqualTo(
                        root.<Integer>get("ano"),
                        filtro.getAnioInicial()
                    )
                );
            }

            // ANIO FINAL
            if (tieneCodigo(filtro.getAnioFinal())) {

                condiciones.add(
                    cb.lessThanOrEqualTo(
                        root.<Integer>get("ano"),
                        filtro.getAnioFinal()
                    )
                );
            }

            return cb.and(
                condiciones.toArray(new Predicate[0])
            );
        };

        return activoRepository.findAll(
            specification,
            Sort.by("codigo").ascending()
        );
    }

    // GENERAR RESUMEN
    public Map<String, Object> resumen(
            ReporteFiltroDTO filtro) {

        List<ActivoFijo> activos = generar(filtro);

        BigDecimal costoTotal = BigDecimal.ZERO;

        BigDecimal depreciacionAcumulada =
            BigDecimal.ZERO;

        for (ActivoFijo activo : activos) {

            if (activo.getCosto() != null) {

                costoTotal = costoTotal.add(
                    activo.getCosto()
                );
            }

            if (activo.getDepAcu() != null) {

                depreciacionAcumulada =
                    depreciacionAcumulada.add(
                        activo.getDepAcu()
                    );
            }
        }

        BigDecimal valorNeto = costoTotal.subtract(
            depreciacionAcumulada
        );

        Map<String, Object> resultado =
            new LinkedHashMap<>();

        resultado.put(
            "cantidadActivos", activos.size()
        );

        resultado.put(
            "costoTotal", costoTotal
        );

        resultado.put(
            "depreciacionAcumulada",
            depreciacionAcumulada
        );

        resultado.put(
            "valorNeto", valorNeto
        );

        resultado.put(
            "fechaCalculoSolicitada",
            filtro.getFechaCalculo()
        );

        resultado.put(
            "ufvSolicitada", filtro.getUfv()
        );

        resultado.put(
            "recalculado", false
        );

        resultado.put(
            "activos", activos
        );

        return resultado;
    }
}