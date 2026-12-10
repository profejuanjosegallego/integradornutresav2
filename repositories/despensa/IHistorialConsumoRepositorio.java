package com.sazon.despensa.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sazon.despensa.modelo.HistorialConsumo;

@Repository
public interface IHistorialConsumoRepositorio extends JpaRepository<HistorialConsumo, UUID> {

    // Consumos de un ítem (navega la relación ítemDespensa.id)
    List<HistorialConsumo> findByÍtemDespensaId(UUID idÍtemDespensa);

    // Consumos dentro de un rango de fechas (incluye los extremos)
    List<HistorialConsumo> findByFechaConsumoBetween(LocalDate desde, LocalDate hasta);

    // Consumos con cantidad mayor a la indicada
    List<HistorialConsumo> findByCantidadConsumidaGreaterThan(Double cantidad);
}