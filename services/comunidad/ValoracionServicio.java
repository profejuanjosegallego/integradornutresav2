package com.sazon.comunidad.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.comunidad.models.Valoracion;
import com.sazon.comunidad.repositories.IValoracionRepositorio;
import com.sazon.comunidad.validations.ValoracionValidacion; 

@Service
public class ValoracionServicio {

    @Autowired
    private IValoracionRepositorio repositorio;

    @Autowired
    private ValoracionValidacion validacion;

    
    public Valoracion guardar(Valoracion datos) {
        
        validacion.validarPuntuacion(datos.getPuntuacion());
        validacion.validarComentario(datos.getComentario());
        validacion.validarIdsObligatorios(datos);

        return repositorio.save(datos);
    }

    
    public List<Valoracion> buscarTodos() {
        return repositorio.findAll();
    }

    
    public Valoracion buscarPorId(UUID id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Valoración no encontrada con id: " + id));
    }

    
    public Valoracion modificar(UUID id, Valoracion datosNuevos) {
        Valoracion existente = buscarPorId(id);

        
        validacion.validarPuntuacion(datosNuevos.getPuntuacion());
        validacion.validarComentario(datosNuevos.getComentario());

        
        existente.setPuntuacion(datosNuevos.getPuntuacion());
        existente.setComentario(datosNuevos.getComentario());

        return repositorio.save(existente);
    }

  
    public void eliminar(UUID id) {
        if (!repositorio.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Valoración no encontrada con id: " + id);
        }
        repositorio.deleteById(id);
    }

   
    public List<Valoracion> buscarPorIdReceta(UUID idReceta) {
        return repositorio.findByIdReceta(idReceta);
    }

    public List<Valoracion> buscarPorPuntuacionMinima(Integer puntuacion) {
        return repositorio.findByPuntuacionGreaterThanEqual(puntuacion);
    }

    public List<Valoracion> buscarPorIdUsuario(UUID idUsuario) {
        return repositorio.findByIdUsuario(idUsuario);
    }
}