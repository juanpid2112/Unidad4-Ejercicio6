package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.programacion4.unidad4ej6.feature.insumo.dtos.response.StockResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.models.MovimientoStock;
import com.programacion4.unidad4ej6.feature.insumo.models.TipoMovimiento;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IMovimientoStokRepository;


@Service
public class StockServiceImpl implements IStockService {

    private final IInsumoRepository insumoRepository;
    private final IMovimientoStokRepository movimientoRepository;

    public StockServiceImpl(IInsumoRepository insumoRepository,
                            IMovimientoStokRepository movimientoRepository) {
        this.insumoRepository = insumoRepository;
        this.movimientoRepository = movimientoRepository;
    }

    @Override
    public StockResponseDTO registrarMovimiento(Long id, Double cantidad, TipoMovimiento tipo) {

        // 🔴 1. Buscar insumo
        Insumo insumo = insumoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insumo no encontrado"));


        // 🔴 2. Validar salida
        if (tipo == TipoMovimiento.SALIDA && insumo.getStockActual() < cantidad) {
            throw new RuntimeException("Stock insuficiente");
        }

        // 🟢 3. Actualizar stock
        if (tipo == TipoMovimiento.ENTRADA) {
            insumo.setStockActual(insumo.getStockActual() + cantidad);
        } else {
            insumo.setStockActual(insumo.getStockActual() - cantidad);
        }

        // 🟡 4. Crear movimiento
        MovimientoStock mov = new MovimientoStock(
                null,
                cantidad,
                tipo,
                LocalDateTime.now(),
                insumo
        );

        // 🔥 mantener relación
        insumo.getMovimientosStock().add(mov);

        movimientoRepository.save(mov);
        insumoRepository.save(insumo);

        // 🔵 5. Respuesta
        return new StockResponseDTO(insumo.getStockActual());
    }
}
