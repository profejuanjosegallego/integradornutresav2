package com.sazon.planificador.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.planificador.models.ListaMercado;
import com.sazon.planificador.models.PlanSemanal;
import com.sazon.planificador.repositories.IListaMercadoRepositorio;
import com.sazon.planificador.repositories.IPlanSemanalRepositorio;
import com.sazon.planificador.validations.ListaMercadoValidacion;

@Service
public class ListaMercadoServicio {

    @Autowired
    private IListaMercadoRepositorio listaMercadoRepositorio;

    @Autowired
    private IPlanSemanalRepositorio planSemanalRepositorio;

    @Autowired
    private ListaMercadoValidacion listaMercadoValidacion;

    public List<ListaMercado> listarTodos() {
        return listaMercadoRepositorio.findAll();
    }

    public ListaMercado buscarPorId(UUID id) {
        return listaMercadoRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró la lista de mercado con id: " + id
                ));
    }

    public List<ListaMercado> buscarPorPlanSemanal(UUID idPlanSemanal) {
        return listaMercadoRepositorio.findByPlanSemanalId(idPlanSemanal);
    }

    public List<ListaMercado> buscarPendientes() {
        return listaMercadoRepositorio.findByCompletadaFalse();
    }

    public List<ListaMercado> buscarPorPresupuestoMaximo(Double presupuestoMaximo) {
        return listaMercadoRepositorio.findByPresupuestoLessThanEqual(presupuestoMaximo);
    }

    public ListaMercado guardar(UUID idPlanSemanal, ListaMercado datos) {
        listaMercadoValidacion.validarNombre(datos.getNombre());
        listaMercadoValidacion.validarPresupuesto(datos.getPresupuesto());
        listaMercadoValidacion.validarPlanExiste(idPlanSemanal);

        PlanSemanal planSemanal = planSemanalRepositorio.findById(idPlanSemanal)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró el plan semanal con id: " + idPlanSemanal
                ));

        datos.setId(null);
        datos.setPlanSemanal(planSemanal);
        if (datos.getCompletada() == null) {
            datos.setCompletada(false);
        }

        return listaMercadoRepositorio.save(datos);
    }

    public ListaMercado modificar(UUID id, ListaMercado datos) {
        ListaMercado existente = buscarPorId(id);

        listaMercadoValidacion.validarNombre(datos.getNombre());
        listaMercadoValidacion.validarPresupuesto(datos.getPresupuesto());

        existente.setNombre(datos.getNombre());
        existente.setPresupuesto(datos.getPresupuesto());
        if (datos.getCompletada() != null) {
            existente.setCompletada(datos.getCompletada());
        }

        return listaMercadoRepositorio.save(existente);
    }

    public void eliminar(UUID id) {
        ListaMercado existente = buscarPorId(id);
        listaMercadoRepositorio.delete(existente);
    }

}
