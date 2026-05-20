package com.programacion4.unidad4ej6.feature.insumo.dtos.request;

import com.programacion4.unidad4ej6.feature.insumo.models.TipoMovimiento;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class MovimientoStockDto {

    @NotNull
    @Positive(message = "La cantidad debe ser mayor a 0")
    private Double cantidad;

    @NotNull(message = "El tipo es obligatorio")
    private TipoMovimiento tipo;

}
