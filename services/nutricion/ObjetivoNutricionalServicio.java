package com.sazon.nutricion.services;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.nutricion.models.ObjetivoNutricional;
import com.sazon.nutricion.models.PerfilAlimentario;
import com.sazon.nutricion.repositories.IObjetivoNutricionalRepositorio;
import com.sazon.nutricion.repositories.IPerfilAlimentarioRepositorio;
import com.sazon.nutricion.validations.ObjetivoNutricionalValidacion;

@Service
public class ObjetivoNutricionalServicio {

    @Autowired
    private IObjetivoNutricionalRepositorio repositorio;

    @Autowired
    private ObjetivoNutricionalValidacion validador;

    @Autowired
    private IPerfilAlimentarioRepositorio perfilAlimentarioRepositorio;

    public ObjetivoNutricional guardar(UUID idPerfilAlimentario, ObjetivoNutricional datos) {
        this.validador.validarMetaCalorías(datos.getMetaCalorías());
        this.validador.validarFechaFin(datos.getFechaInicio(), datos.getFechaFin());
        this.validador.validarPerfilExiste(idPerfilAlimentario);
        this.validador.validarDescripción(datos.getDescripción());

        PerfilAlimentario perfil = this.perfilAlimentarioRepositorio.findById(idPerfilAlimentario).get();
        datos.setPerfilAlimentario(perfil);
        datos.setId(null);
        return this.repositorio.save(datos);
    }

    public ObjetivoNutricional buscarPorId(UUID id) {
        return this.repositorio.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "No existe un objetivo nutricional con el id " + id));
    }

    public List<ObjetivoNutricional> buscarTodos() {
        return this.repositorio.findAll();
    }

    public ObjetivoNutricional modificar(UUID id, ObjetivoNutricional datos) {
        ObjetivoNutricional existente = buscarPorId(id);

        this.validador.validarMetaCalorías(datos.getMetaCalorías());
        this.validador.validarFechaFin(datos.getFechaInicio(), datos.getFechaFin());
        this.validador.validarDescripción(datos.getDescripción());

        existente.setDescripción(datos.getDescripción());
        existente.setMetaCalorías(datos.getMetaCalorías());
        existente.setFechaInicio(datos.getFechaInicio());
        existente.setFechaFin(datos.getFechaFin());
        return this.repositorio.save(existente);
    }

    public boolean eliminar(UUID id) {
        ObjetivoNutricional existente = buscarPorId(id);
        this.repositorio.delete(existente);
        return true;
    }

    public List<ObjetivoNutricional> buscarPorPerfilAlimentarioId(UUID idPerfilAlimentario) {
        return this.repositorio.findByPerfilAlimentarioId(idPerfilAlimentario);
    }

    public List<ObjetivoNutricional> buscarPorFechaFinAfter(LocalDate fecha) {
        return this.repositorio.findByFechaFinAfter(fecha);
    }

    public List<ObjetivoNutricional> buscarPorMetaCaloríasBetween(Integer mínimo, Integer máximo) {
        return this.repositorio.findByMetaCaloríasBetween(mínimo, máximo);
    }
}
