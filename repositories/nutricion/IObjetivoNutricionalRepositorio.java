package com.sazon.nutricion.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sazon.nutricion.models.ObjetivoNutricional;

@Repository
public interface IObjetivoNutricionalRepositorio extends JpaRepository<ObjetivoNutricional, UUID> {

    List<ObjetivoNutricional> findByPerfilAlimentarioId(UUID idPerfilAlimentario);

    List<ObjetivoNutricional> findByFechaFinAfter(LocalDate fecha);

    List<ObjetivoNutricional> findByMetaCaloríasBetween(Integer mínimo, Integer máximo);
}
