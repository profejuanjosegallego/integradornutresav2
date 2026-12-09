package com.sazon.despensa.services;

import com.sazon.despensa.models.Despensa;
import com.sazon.despensa.models.Sugerencia;
import com.sazon.despensa.repositories.IDespensaRepositorio;
import com.sazon.despensa.repositories.ISugerenciaRepositorio;
import com.sazon.despensa.validations.SugerenciaValidacion;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SugerenciaServicio {

    @Autowired
    private ISugerenciaRepositorio sugerenciaRepositorio;

    @Autowired
    private SugerenciaValidacion sugerenciaValidacion;

    @Autowired
    private IDespensaRepositorio despensaRepositorio;

    public Sugerencia guardar(UUID idDespensa, Sugerencia datos) {
        sugerenciaValidacion.validarPorcentajeCoincidencia(datos.getPorcentajeCoincidencia());
        sugerenciaValidacion.validarFechaGeneración(datos.getFechaGeneración());
        sugerenciaValidacion.validarDespensaActiva(idDespensa);

        Despensa despensa = despensaRepositorio.findById(idDespensa).get();
        datos.setDespensa(despensa);
        return sugerenciaRepositorio.save(datos);
    }

    public Sugerencia buscarPorId(UUID id) {
        return sugerenciaRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Sugerencia no encontrada"));
    }

    public List<Sugerencia> buscarTodos() {
        return sugerenciaRepositorio.findAll();
    }

    public Sugerencia modificar(UUID id, Sugerencia datos) {
        Sugerencia sugerencia = buscarPorId(id);

        sugerenciaValidacion.validarPorcentajeCoincidencia(datos.getPorcentajeCoincidencia());
        sugerenciaValidacion.validarFechaGeneración(datos.getFechaGeneración());

        sugerencia.setFechaGeneración(datos.getFechaGeneración());
        sugerencia.setPorcentajeCoincidencia(datos.getPorcentajeCoincidencia());
        sugerencia.setAceptada(datos.getAceptada());
        sugerencia.setIdReceta(datos.getIdReceta());
        return sugerenciaRepositorio.save(sugerencia);
    }

    public boolean eliminar(UUID id) {
        buscarPorId(id);
        sugerenciaRepositorio.deleteById(id);
        return true;
    }

    public List<Sugerencia> buscarPorDespensaIdOrderByPorcentajeCoincidenciaDesc(UUID idDespensa) {
        return sugerenciaRepositorio.findByDespensaIdOrderByPorcentajeCoincidenciaDesc(idDespensa);
    }

    public List<Sugerencia> buscarPorAceptadaTrue() {
        return sugerenciaRepositorio.findByAceptadaTrue();
    }

    public List<Sugerencia> buscarPorPorcentajeCoincidenciaGreaterThanEqual(Double porcentaje) {
        return sugerenciaRepositorio.findByPorcentajeCoincidenciaGreaterThanEqual(porcentaje);
    }
}
