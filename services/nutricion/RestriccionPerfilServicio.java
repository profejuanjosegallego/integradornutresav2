package com.sazon.nutricion.services;

import com.sazon.nutricion.models.Alergeno;
import com.sazon.nutricion.models.PerfilAlimentario;
import com.sazon.nutricion.models.RestriccionPerfil;
import com.sazon.nutricion.models.helpers.TipoRestriccion;
import com.sazon.nutricion.repositories.IAlergenoRepositorio;
import com.sazon.nutricion.repositories.IPerfilAlimentarioRepositorio;
import com.sazon.nutricion.repositories.IRestriccionPerfilRepositorio;
import com.sazon.nutricion.validations.RestriccionPerfilValidacion;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class RestriccionPerfilServicio {

    @Autowired
    private IRestriccionPerfilRepositorio repositorio;

    @Autowired
    private RestriccionPerfilValidacion validacion;

    @Autowired
    private IPerfilAlimentarioRepositorio perfilRepositorio;

    @Autowired
    private IAlergenoRepositorio alergenoRepositorio;

    public RestriccionPerfil guardar(UUID idPerfilAlimentario, UUID idAlergeno, RestriccionPerfil datos) {
        if (datos == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Los datos de la restricción son obligatorios");
        }

        validacion.validarTipo(datos.getTipo());
        validacion.validarFechaRegistro(datos.getFechaRegistro());
        validacion.validarPadres(idPerfilAlimentario, idAlergeno);
        validarLongitudObservacion(datos.getObservacion());

        PerfilAlimentario perfil = perfilRepositorio.findById(idPerfilAlimentario).get();
        Alergeno alergeno = alergenoRepositorio.findById(idAlergeno).get();

        // el id lo genera la base de datos
        datos.setId(null);
        datos.setPerfilAlimentario(perfil);
        datos.setAlergeno(alergeno);
        return repositorio.save(datos);
    }

    public RestriccionPerfil buscarPorId(UUID id) {
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo id es obligatorio");
        }
        return repositorio.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe una restricción de perfil con el id " + id));
    }

    public List<RestriccionPerfil> buscarTodos() {
        return repositorio.findAll();
    }

    public RestriccionPerfil modificar(UUID id, RestriccionPerfil datos) {
        RestriccionPerfil existente = buscarPorId(id);
        if (datos == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Los datos de la restricción son obligatorios");
        }

        if (datos.getTipo() != null) {
            validacion.validarTipo(datos.getTipo());
            existente.setTipo(datos.getTipo());
        }
        if (datos.getObservacion() != null) {
            validarLongitudObservacion(datos.getObservacion());
            existente.setObservacion(datos.getObservacion());
        }
        if (datos.getFechaRegistro() != null) {
            validacion.validarFechaRegistro(datos.getFechaRegistro());
            existente.setFechaRegistro(datos.getFechaRegistro());
        }

        return repositorio.save(existente);
    }

    public boolean eliminar(UUID id) {
        RestriccionPerfil existente = buscarPorId(id);
        repositorio.delete(existente);
        return true;
    }

    public List<RestriccionPerfil> buscarPorPerfilAlimentarioId(UUID idPerfilAlimentario) {
        return repositorio.findByPerfilAlimentario_Id(idPerfilAlimentario);
    }

    public List<RestriccionPerfil> buscarPorAlergenoId(UUID idAlergeno) {
        return repositorio.findByAlergeno_Id(idAlergeno);
    }

    public List<RestriccionPerfil> buscarPorTipo(TipoRestriccion tipo) {
        return repositorio.findByTipo(tipo);
    }

    private void validarLongitudObservacion(String observacion) {
        if (observacion != null && observacion.length() > 255) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El campo observacion no puede superar los 255 caracteres");
        }
    }
}
