package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;


import com.programacion4.unidad4ej6.feature.insumo.models.TipoMovimiento;   
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.StockResponseDTO;

public interface IStockService {
    StockResponseDTO registrarMovimiento(Long id, Double cantidad, TipoMovimiento tipo);
}
