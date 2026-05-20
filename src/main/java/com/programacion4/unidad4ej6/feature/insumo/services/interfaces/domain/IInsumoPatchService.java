package com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoPatchRequestDto;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDto;

public interface IInsumoPatchService {
    InsumoResponseDto actualizarPrecio(Long id, InsumoPatchRequestDto dto);
}
