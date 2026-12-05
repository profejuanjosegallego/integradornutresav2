package com.sazon.planificador.services;

import com.cesde.sazon.planificador.entity.PlanSemanal;
import com.cesde.sazon.planificador.repository.IPlanSemanalRepositorio;
import com.sazon.planificador.validations.PlanSemanalValidacion;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PlanSemanalServicio {

    @Autowired
    private IPlanSemanalRepositorio repositorio;

    @Autowired
    private PlanSemanalValidacion validador;

    public PlanSemanal guardar(PlanSemanal datos) {
        this.validador.validarNombre(datos.getNombre());
        this.validador.validarFechaFin(datos.getFechaFin(), datos.getFechaInicio());
        this.validador.validarUnSoloPlanActivo(datos.getIdUsuario(), datos.getActivo());
        return this.repositorio.save(datos);
    }

    public PlanSemanal buscarPorId(UUID id) {
        Optional<PlanSemanal> planBuscado = this.repositorio.findById(id);
        if (!planBuscado.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Id no encontrado");
        } else {
            return planBuscado.get();
        }
    }

    public List<PlanSemanal> buscarTodos() {
        return this.repositorio.findAll();
    }

    public PlanSemanal modificar(UUID id, PlanSemanal datos) {
    
        PlanSemanal planEncontrado = this.buscarPorId(id);

     this.validador.validarNombre(datos.getNombre());
     this.validador.validarFechaFin(datos.getFechaFin(), datos.getFechaInicio());

        if (!Boolean.TRUE.equals(planEncontrado.getActivo())) {
            this.validador.validarUnSoloPlanActivo(planEncontrado.getIdUsuario(), datos.getActivo());
        }

        planEncontrado.setNombre(datos.getNombre());
        planEncontrado.setFechaInicio(datos.getFechaInicio());
        planEncontrado.setFechaFin(datos.getFechaFin());
        planEncontrado.setActivo(datos.getActivo());

        return this.repositorio.save(planEncontrado);
    }

    public boolean eliminar(UUID id) {
        Optional<PlanSemanal> planBuscado = this.repositorio.findById(id);
        if (!planBuscado.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Id no encontrado");
        } else {
            this.repositorio.deleteById(id);
            return true;
        }
    }

    public List<PlanSemanal> buscarPorIdUsuario(UUID idUsuario) {
        return this.repositorio.findByIdUsuario(idUsuario);
    }

    public Optional<PlanSemanal> buscarPorIdUsuarioAndActivoTrue(UUID idUsuario) {
        return this.repositorio.findByIdUsuarioAndActivoTrue(idUsuario);
    }

    public List<PlanSemanal> buscarPorFechaInicioBetween(LocalDate desde, LocalDate hasta) {
        return this.repositorio.findByFechaInicioBetween(desde, hasta);
    }
}