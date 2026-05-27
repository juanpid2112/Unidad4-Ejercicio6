package com.programacion4.unidad4ej6.feature.insumo.dtos.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import com.programacion4.unidad4ej6.feature.insumo.models.TipoMovimiento;

@Data
public class MovimientoStockDTO {

    @NotNull
    @DecimalMin(value = "0.01", inclusive = true)
    private Double cantidad;

    @NotNull
    private TipoMovimiento tipo; // ENTRADA o SALIDA
}