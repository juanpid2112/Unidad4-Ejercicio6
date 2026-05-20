package com.programacion4.unidad4ej6.feature.insumo.dtos.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InsumoResponseDto {
    private Long id;
    private String nombre;
    private String codigoInterno;
    private Double stockActual;
    private Boolean activo;
    private Double precioActual;
}