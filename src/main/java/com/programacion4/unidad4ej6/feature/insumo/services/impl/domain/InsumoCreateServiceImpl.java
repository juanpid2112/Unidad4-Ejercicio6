package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.mappers.InsumoMapper;
import com.programacion4.unidad4ej6.feature.insumo.models.HistorialPrecio;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IHistorialPrecioRepository;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoCreateService;

@Service
public class InsumoCreateServiceImpl implements IInsumoCreateService {

    private final IInsumoRepository insumoRepository;
    private final IHistorialPrecioRepository historialRepository;
    private final InsumoMapper mapper;

    public InsumoCreateServiceImpl(IInsumoRepository insumoRepository,
            IHistorialPrecioRepository historialRepository,
            InsumoMapper mapper) {
        this.insumoRepository = insumoRepository;
        this.historialRepository = historialRepository;
        this.mapper = mapper;
    }

    @Override
    public InsumoResponseDTO create(InsumoCreateDTO dto) {

        // 🔴 1. VALIDAR CÓDIGO ÚNICO
        if (insumoRepository.existsByCodigoInterno(dto.getCodigoInterno())) {
            throw new RuntimeException("El código ya existe");
        }

        // 🟢 2. CREAR INSUMO (mapper)
        Insumo insumo = mapper.toEntity(dto);

        // 💾 3. GUARDAR INSUMO
        insumo = insumoRepository.save(insumo);

        // 🟡 4. CREAR HISTORIAL DE PRECIO
        HistorialPrecio historial = new HistorialPrecio(
                null,
                dto.getPrecioInicial(),
                LocalDateTime.now(),
                insumo);

        historialRepository.save(historial);

        insumo.getHistorialPrecios().add(historial);

        // 🔵 5. DEVOLVER RESPUESTA
        return mapper.toResponse(insumo);
    }
}