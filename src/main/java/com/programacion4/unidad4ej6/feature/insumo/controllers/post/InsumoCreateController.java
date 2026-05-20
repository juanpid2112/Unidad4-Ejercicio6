package com.programacion4.unidad4ej6.feature.insumo.controllers.post;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.programacion4.unidad4ej6.config.BaseResponse;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateRequestDto;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDto;
import com.programacion4.unidad4ej6.feature.insumo.services.impl.domain.InsumoCreateService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/insumos")

public class InsumoCreateController {
    private final InsumoCreateService insumoCreateService;

    @PostMapping
    public ResponseEntity<BaseResponse<InsumoResponseDto>> crearInsumo(@Valid @RequestBody InsumoCreateRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(
            BaseResponse.ok(
                insumoCreateService.crearInsumo(dto),
                "Producto creado correctamente"
        ));
    }
}
