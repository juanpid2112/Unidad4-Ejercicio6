package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.programacion4.unidad4ej6.config.exceptions.BadRequestException;
import com.programacion4.unidad4ej6.config.exceptions.NotFoundException;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoPatchRequestDto;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDto;
import com.programacion4.unidad4ej6.feature.insumo.mappers.InsumoMapper;
import com.programacion4.unidad4ej6.feature.insumo.models.HistorialPrecio;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IHistorialPrecioRepository;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoPatchService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor

public class InsumoPatchService implements IInsumoPatchService {

    private final IHistorialPrecioRepository historialPrecioRepository;
    private final IInsumoRepository insumoRepository;

    @Override
    public InsumoResponseDto actualizarPrecio(Long id, InsumoPatchRequestDto dto) {

        Insumo insumo = insumoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Insumo no encontrado"));

        HistorialPrecio ultimoPrecio = historialPrecioRepository
                .findTopByInsumoIdOrderByFechaEntradaVigenciaDesc(id)
                .orElse(null);

        // validamos q el precio encontrado sea diferente al ultimo
        if (ultimoPrecio.getPrecio().equals(dto.getNuevoPrecio())) {
            throw new BadRequestException("El nuevo precio debe ser diferente al actual");
        }

        // no reemplazamos, sino q creamos nuevo historial
        HistorialPrecio nuevoHistorial = new HistorialPrecio();
        nuevoHistorial.setPrecio(dto.getNuevoPrecio());
        nuevoHistorial.setFechaEntradaVigencia(LocalDateTime.now());
        nuevoHistorial.setInsumo(insumo);

        historialPrecioRepository.save(nuevoHistorial);

        // agregamos el historial a la lista de precios del insumo
        insumo.getHistorialPrecios().add(nuevoHistorial);

        Double precioActual = nuevoHistorial.getPrecio();

        return InsumoMapper.toResponseDto(insumo, precioActual);
    }
}
