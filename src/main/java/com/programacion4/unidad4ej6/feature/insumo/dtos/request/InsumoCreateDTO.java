package com.programacion4.unidad4ej6.feature.insumo.dtos.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import lombok.Data;

@Data
public class InsumoCreateDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 50, message = "El nombre debe tener entre 3 y 50 caracteres")
    private String nombre;

    @NotBlank(message = "El código interno es obligatorio")
    @Pattern(regexp = "LUMI-\\d{4}", message = "El código debe tener formato LUMI-XXXX")
    private String codigoInterno;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    private Double precioInicial;

    @NotNull(message = "El stock es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El stock no puede ser negativo")
    private Double stockActual;
}