package com.programacion4.unidad4ej6.feature.insumo.dtos.request;

import lombok.Data;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;    

@Data

public class PrecioUpdateDTO {
    
    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    private Double nuevoPrecio;
}
