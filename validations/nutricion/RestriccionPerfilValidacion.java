package com.sazon.nutricion.validations;

import com.sazon.nutricion.models.helpers.TipoRestriccion;
import com.sazon.nutricion.repositories.IAlergenoRepositorio;
import com.sazon.nutricion.repositories.IPerfilAlimentarioRepositorio;
import java.time.LocalDate;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class RestriccionPerfilValidacion {

    @Autowired
    private IPerfilAlimentarioRepositorio perfilRepositorio;

    @Autowired
    private IAlergenoRepositorio alergenoRepositorio;

    public void validarTipo(TipoRestriccion tipo) {
        if (tipo == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo tipo es obligatorio");
        }
    }

    public void validarFechaRegistro(LocalDate fechaRegistro) {
        if (fechaRegistro == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo fechaRegistro es obligatorio");
        }
    }

    public void validarPadres(UUID idPerfilAlimentario, UUID idAlergeno) {
        if (idPerfilAlimentario == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo idPerfilAlimentario es obligatorio");
        }
        if (!perfilRepositorio.existsById(idPerfilAlimentario)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El perfil alimentario indicado no existe");
        }
        if (idAlergeno == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El campo idAlergeno es obligatorio");
        }
        if (!alergenoRepositorio.existsById(idAlergeno)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El alérgeno indicado no existe");
        }
    }
}
