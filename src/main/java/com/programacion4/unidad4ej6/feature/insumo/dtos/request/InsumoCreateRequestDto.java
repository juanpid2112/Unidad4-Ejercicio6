package com.programacion4.unidad4ej6.feature.insumo.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class InsumoCreateRequestDto {
    @NotBlank(message = "el nombre es obligatorio")
    @Size(min = 3, max = 50, message = "el nombre debe tener entre 3 y 50 caracteres")
    private String nombre;

    @NotBlank(message = "el codigo interno es obligatorio")
    @Pattern(regexp = "^LUMI-\\d{4}$", message = "el codigo debe tener formato LUMI-XXXX")
    private String codigoInterno;

    @NotNull(message = "el precio inicial es obligatorio")
    @Positive(message = "el precio debe ser mayor a 0")
    private Double precioInicial;
}
