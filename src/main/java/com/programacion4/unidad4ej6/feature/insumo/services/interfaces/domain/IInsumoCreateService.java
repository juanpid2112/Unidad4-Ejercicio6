package com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateRequestDto;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDto;

public interface IInsumoCreateService {
    InsumoResponseDto crearInsumo(InsumoCreateRequestDto dto);
}
