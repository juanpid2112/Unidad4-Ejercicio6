package com.programacion4.unidad4ej6.feature.insumo.services.impl.domain;

import java.util.List;
import org.springframework.stereotype.Service;
import com.programacion4.unidad4ej6.feature.insumo.models.Insumo;
import com.programacion4.unidad4ej6.feature.insumo.repositories.IInsumoRepository;
import com.programacion4.unidad4ej6.feature.insumo.services.interfaces.domain.IInsumoGetService;

@Service
public class InsumoGetServiceImpl implements IInsumoGetService {

    private final IInsumoRepository insumoRepository;

    public InsumoGetServiceImpl(IInsumoRepository insumoRepository) {
        this.insumoRepository = insumoRepository;
    }

    @Override
    public List<Insumo> getAll() {
        return (List<Insumo>) insumoRepository.findAll();
    }
}
