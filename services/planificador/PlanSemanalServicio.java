package com.sazon.planificador.services;

import com.cesde.sazon.planificador.entity.PlanSemanal;
import com.cesde.sazon.planificador.repository.IPlanSemanalRepositorio;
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
private  IPlanSemanalRepositorio repositorio;




public PlanSemanal guardar (PlanSemanal datos){


    return this.repositorio.save(datos);
}

public PlanSemanal buscarPorId (UUID id){
   Optional<PlanSemanal> planBuscado = this.repositorio.findById(id);
   if (!planBuscado.isPresent()) {
    throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Id no encontrado");
   } else {
   return planBuscado.get();
   }
}

public PlanSemanal modificar (UUID id, PlanSemanal datos){
    Optional<PlanSemanal> planBuscado = this.repositorio.findById(id);
    if (!planBuscado.isPresent()) {
     throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Id no encontrado");   
    } else {
        PlanSemanal planEncontrado = planBuscado.get();
        
        
        planEncontrado.setNombre(datos.getNombre());
        planEncontrado.setFechaInicio(datos.getFechaInicio());
        planEncontrado.setFechaFin(datos.getFechaFin());
        planEncontrado.setActivo(datos.getActivo());
        return this.repositorio.save(planEncontrado);
    }
}

public Boolean eliminar (UUID id){
    Optional<PlanSemanal> planBuscado = this.repositorio.findById(id);
    if (!planBuscado.isPresent()) {
       throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Id no encontrado");    
    } else {
        this.repositorio.deleteById(id);
        return true;
    }
}

public List<PlanSemanal> buscarPorIdDeUsuario(UUID idUsuario){    
List<PlanSemanal> idBuscado = this.repositorio.findByIdUsuario(idUsuario);
  if (idBuscado.isEmpty()) {
     throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Id no encontrado");
  } else {
    return idBuscado;
  }
}

public PlanSemanal buscarUsuarioActivoTrue (UUID idUsuario){
    Optional<PlanSemanal> usuarioBuscado = this.repositorio.findByIdUsuarioAndActivoTrue(idUsuario);
    if (!usuarioBuscado.isPresent()) {
       throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Id no encontrado");
    } else {
       return usuarioBuscado.get();
    }
}

public List <PlanSemanal> verificarRangoDeFecha (LocalDate desde, LocalDate hasta){
    List <PlanSemanal> fechaBuscada = this.repositorio.findByFechaInicioBetween(desde, hasta);
    if (desde == null || hasta == null || desde.isAfter(hasta)) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"fecha inválida");
    } else {
        return fechaBuscada;
    }
}
}
