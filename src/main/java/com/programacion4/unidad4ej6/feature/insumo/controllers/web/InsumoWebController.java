package com.programacion4.unidad4ej6.feature.insumo.controllers.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.programacion4.unidad4ej6.feature.insumo.dtos.request.InsumoCreateDTO;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoGetService;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoCreateService;

@Controller
public class InsumoWebController {

    private final IInsumoCreateService createService;
    private final IInsumoGetService getService;

    public InsumoWebController(IInsumoCreateService createService, IInsumoGetService getService) {
        this.createService = createService;
        this.getService = getService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/insumos/registro")
    public String mostrarFormulario(Model model) {
        model.addAttribute("insumo", new InsumoCreateDTO());
        return "form-insumo";
    }

    @PostMapping("/insumos/registro")
    public String guardarInsumo(InsumoCreateDTO dto) {
        createService.create(dto);
        return "redirect:/insumos/listado";
    }

    @GetMapping("/insumos/listado")
    public String listarInsumos(Model model) {
        model.addAttribute("insumos", getService.getAll());
        return "listado-insumos";
    }
}
