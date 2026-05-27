package com.programacion4.unidad4ej6.feature.insumo.mappers;

import org.springframework.stereotype.Component;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;

@Component
public class InsumoMapper {

    // 🔄 DTO → ENTITY
    public Insumo toEntity(InsumoCreateDTO dto) {
        Insumo insumo = new Insumo();
        insumo.setNombre(dto.getNombre());
        insumo.setCodigoInterno(dto.getCodigoInterno());
        insumo.setStockActual(dto.getStockActual());
        insumo.setActivo(true);
        return insumo;
    }

    // 🔄 ENTITY → DTO
    public InsumoResponseDTO toResponse(Insumo insumo) {
        InsumoResponseDTO dto = new InsumoResponseDTO();

        dto.setId(insumo.getId());
        dto.setNombre(insumo.getNombre());
        dto.setCodigoInterno(insumo.getCodigoInterno());

        insumo.setStockActual(0.0);
        insumo.setActivo(true);

        return dto;
    }
}
