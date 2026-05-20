package com.programacion4.unidad4ej6.feature.insumo.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.programacion4.unidad4ej6.feature.insumo.models.HistorialPrecio;

@Repository
public interface IHistorialPrecioRepository extends CrudRepository<HistorialPrecio, Long> {
    Optional<HistorialPrecio> findTopByInsumoIdOrderByFechaEntradaVigenciaDesc(Long insumoId);
}
