package com.cesde.sazon.planificador.repository;

import com.cesde.sazon.planificador.entity.PlanSemanal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPlanSemanalRepositorio extends JpaRepository<PlanSemanal, UUID> {

    List<PlanSemanal>findById(UUID id);

    List<PlanSemanal> findByIdUsuario(UUID idUsuario);

    Optional<PlanSemanal> findByIdUsuarioAndActivoTrue(UUID idUsuario);

    List<PlanSemanal> findByFechaInicioBetween(LocalDate desde, LocalDate hasta);

   Boolean existsByIdUsuarioAndActivoTrue(UUID idUsuario);

   Optional <PlanSemanal> findByFechaFin(LocalDate fechaFin, LocalDate fechaInicio);
}


