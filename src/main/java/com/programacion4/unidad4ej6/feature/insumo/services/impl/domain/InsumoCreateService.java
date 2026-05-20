package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import com.programacion4.unidad4ej6.config.exceptions.BadRequestException;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateRequestDto;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDto;
import com.programacion4.unidad4ej6.feature.insumo.mappers.InsumoMapper;
import com.programacion4.unidad4ej6.feature.insumo.models.HistorialPrecio;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IHistorialPrecioRepository;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoCreateService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor

public class InsumoCreateService implements IInsumoCreateService {

    private final IInsumoRepository insumoRepository;
    private final IHistorialPrecioRepository historialPrecioRepository;

    @Override
    public InsumoResponseDto crearInsumo(InsumoCreateRequestDto dto) {

        if (insumoRepository.existsByCodigoInterno(dto.getCodigoInterno())) {
            throw new BadRequestException("El código interno ya existe");
        }

        Insumo insumoAGuardar = InsumoMapper.toEntity(dto);
        Insumo insumoGuardado = insumoRepository.save(insumoAGuardar);

        HistorialPrecio historial = new HistorialPrecio();
        historial.setPrecio(dto.getPrecioInicial());
        historial.setInsumo(insumoGuardado);
        historial.setFechaEntradaVigencia(LocalDateTime.now());

        historialPrecioRepository.save(historial);

        insumoGuardado.getHistorialPrecios().add(historial);
        
        return InsumoMapper.toResponseDto(insumoGuardado, dto.getPrecioInicial());
    }
}
