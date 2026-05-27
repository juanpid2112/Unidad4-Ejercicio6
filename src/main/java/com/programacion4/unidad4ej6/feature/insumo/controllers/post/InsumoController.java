package com.programacion4.unidad4ej6.feature.insumo.controllers.post;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.programacion4.unidad4ej6.config.BaseResponse;
import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.dtos.response.InsumoResponseDTO;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoCreateService;

@RestController
@RequestMapping("/insumos")
public class InsumoController {

    private final IInsumoCreateService createService;

    public InsumoController(IInsumoCreateService createService) {
        this.createService = createService;
    }

    @PostMapping
    public ResponseEntity<BaseResponse<InsumoResponseDTO>> create(
            @Valid @RequestBody InsumoCreateDTO dto) {

        InsumoResponseDTO response = createService.create(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(BaseResponse.ok(response, "Insumo creado correctamente"));
    }
}
