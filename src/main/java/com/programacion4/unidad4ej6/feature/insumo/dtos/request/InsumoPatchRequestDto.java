package com.programacion4.unidad4ej6.feature.insumo.dtos.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data

public class InsumoPatchRequestDto {
    @NotNull(message = "el precio es obligatorio")
    @Positive(message = "el precio debe ser un numero positivo")
    private Double nuevoPrecio;
}
