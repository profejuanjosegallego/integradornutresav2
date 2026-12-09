package com.sazon.planificador.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sazon.planificador.models.ListaMercado;

@Repository
public interface IListaMercadoRepositorio extends JpaRepository<ListaMercado, UUID> {

    List<ListaMercado> findByPlanSemanalId(UUID idPlanSemanal);

    List<ListaMercado> findByCompletadaFalse();

    List<ListaMercado> findByPresupuestoLessThanEqual(Double presupuesto);

}
