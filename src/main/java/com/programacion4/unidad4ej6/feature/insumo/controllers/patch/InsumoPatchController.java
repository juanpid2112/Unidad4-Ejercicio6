package com.programacion4.unidad4ej6.feature.insumo.controllers.patch;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.programacion4.unidad4ej6.config.BaseResponse;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.PrecioUpdateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoUpdatePrecioService;

@RestController
@RequestMapping("/insumos")
public class InsumoPatchController {

    private final IInsumoUpdatePrecioService service;

    public InsumoPatchController(IInsumoUpdatePrecioService service) {
        this.service = service;
    }

    @PatchMapping("{id}/precio")
    public ResponseEntity<BaseResponse<InsumoResponseDTO>> updatePrecio(
            @PathVariable Long id,
            @Valid @RequestBody PrecioUpdateDTO dto) {

        InsumoResponseDTO response = service.updatePrecio(id, dto.getNuevoPrecio());

        return ResponseEntity.ok(
                BaseResponse.ok(response, "Precio actualizado correctamente")
        );
    }
}