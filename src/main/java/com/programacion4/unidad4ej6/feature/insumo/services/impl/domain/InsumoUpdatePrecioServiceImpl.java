package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.mappers.InsumoMapper;
import com.programacion4.unidad4ej6.feature.insumo.models.HistorialPrecio;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IHistorialPrecioRepository;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoUpdatePrecioService;

@Service
public class InsumoUpdatePrecioServiceImpl implements IInsumoUpdatePrecioService {

    private final IInsumoRepository insumoRepository;
    private final IHistorialPrecioRepository historialRepository;
    private final InsumoMapper mapper;

    public InsumoUpdatePrecioServiceImpl(IInsumoRepository insumoRepository,
            IHistorialPrecioRepository historialRepository,
            InsumoMapper mapper) {
        this.insumoRepository = insumoRepository;
        this.historialRepository = historialRepository;
        this.mapper = mapper;
    }

    @Override
    public InsumoResponseDTO updatePrecio(Long id, Double nuevoPrecio) {

        // 🔴 1. Buscar insumo
        Insumo insumo = insumoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insumo no encontrado"));

        // 🟡 2. Obtener último precio
        HistorialPrecio ultimo = insumo.getHistorialPrecios()
                .stream()
                .reduce((first, second) -> second)
                .orElse(null);

        // 🔴 3. Validar que sea distinto
        if (ultimo != null && ultimo.getPrecio().equals(nuevoPrecio)) {
            throw new RuntimeException("El precio ya es el mismo");
        }

        // 🟢 4. Crear nuevo historial
        HistorialPrecio nuevo = new HistorialPrecio(
                null,
                nuevoPrecio,
                LocalDateTime.now(),
                insumo);

        historialRepository.save(nuevo);
        insumo.getHistorialPrecios().add(nuevo);
        historialRepository.save(nuevo);
        // 🔵 5. Respuesta
        return mapper.toResponse(insumo);
    }
}
