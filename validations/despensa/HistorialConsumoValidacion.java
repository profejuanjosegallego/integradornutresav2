package com.sazon.despensa.validations;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.despensa.modelo.ÍtemDespensa;
import com.sazon.despensa.repositories.IÍtemDespensaRepositorio;

@Component
public class HistorialConsumoValidacion {

    @Autowired
    private IÍtemDespensaRepositorio ítemDespensaRepositorio;

    // ---------- Validaciones de formato ----------

    public void validarCantidadConsumida(Double cantidadConsumida) {
        if (cantidadConsumida == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "cantidadConsumida: es obligatoria");
        }
        if (cantidadConsumida <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "cantidadConsumida: debe ser mayor que 0");
        }
    }

    public void validarFechaConsumo(LocalDate fechaConsumo) {
        if (fechaConsumo == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "fechaConsumo: es obligatoria");
        }
        if (fechaConsumo.isAfter(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "fechaConsumo: no puede ser una fecha futura");
        }
    }

    // ---------- Validación de negocio ----------

    public void validarNoSuperaElÍtem(UUID idÍtemDespensa, Double cantidadConsumida) {
        if (idÍtemDespensa == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "idÍtemDespensa: es obligatorio");
        }
        if (cantidadConsumida == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "cantidadConsumida: es obligatoria para compararla con la cantidad del ítem");
        }

        ÍtemDespensa ítem = ítemDespensaRepositorio.findById(idÍtemDespensa)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "idÍtemDespensa: no existe un ítem de despensa con ese id"));

        if (cantidadConsumida > ítem.getCantidad()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "cantidadConsumida: no puede ser mayor que la cantidad disponible en el ítem ("
                            + ítem.getCantidad() + ")");
        }
    }
}