package com.programacion4.unidad4ej6.feature.insumo.mappers;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateRequestDto;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDto;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;

public class InsumoMapper {
    public static Insumo toEntity(InsumoCreateRequestDto dto) {
        return Insumo.builder()
                .nombre(dto.getNombre())
                .codigoInterno(dto.getCodigoInterno())
                .stockActual(0.0)
                .activo(true)
                .build();
    }

    public static InsumoResponseDto toResponseDto(Insumo insumo, Double precioActual) {
        return InsumoResponseDto.builder()
                .id(insumo.getId())
                .nombre(insumo.getNombre())
                .codigoInterno(insumo.getCodigoInterno())
                .stockActual(insumo.getStockActual())
                .activo(insumo.getActivo())
                .precioActual(precioActual)
                .build();
    }
}
