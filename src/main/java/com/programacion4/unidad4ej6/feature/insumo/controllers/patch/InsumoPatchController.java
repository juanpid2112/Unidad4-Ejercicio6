package com.programacion4.unidad4ej6.feature.insumo.controllers.patch;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.programacion4.unidad4ej6.config.BaseResponse;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoPatchRequestDto;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDto;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoPatchService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/insumos")

public class InsumoPatchController {
    private final IInsumoPatchService insumoPatchService;

    @PatchMapping("/{id}/precio")
    public ResponseEntity<BaseResponse<InsumoResponseDto>> actualizarPrecio(@PathVariable Long id,
            @Valid @RequestBody InsumoPatchRequestDto dto) {
        return ResponseEntity.ok(
                BaseResponse.ok(
                        insumoPatchService.actualizarPrecio(id, dto),
                        "precio actualizado correctamente"));
    }
}
