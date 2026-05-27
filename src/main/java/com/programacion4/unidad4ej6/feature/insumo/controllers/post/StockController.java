package com.programacion4.unidad4ej6.feature.insumo.controllers.post;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.programacion4.unidad4ej6.config.BaseResponse;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.MovimientoStockDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.StockResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.services.impl.domain.IStockService;

@RestController
@RequestMapping("/insumos")
public class StockController {

    private final IStockService stockService;

    public StockController(IStockService stockService) {
        this.stockService = stockService;
    }

    @PostMapping("/{id}/stock")
    public ResponseEntity<BaseResponse<StockResponseDTO>> registrarMovimiento(
            @PathVariable Long id,
            @Valid @RequestBody MovimientoStockDTO dto) {

        StockResponseDTO response = stockService.registrarMovimiento(
                id,
                dto.getCantidad(),
                dto.getTipo()
        );

        return ResponseEntity.ok(
                BaseResponse.ok(response, "Movimiento registrado correctamente")
        );
    }
}