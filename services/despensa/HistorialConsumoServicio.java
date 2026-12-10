package com.sazon.despensa.services;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.despensa.modelo.HistorialConsumo;
import com.sazon.despensa.modelo.ÍtemDespensa;
import com.sazon.despensa.repositories.IHistorialConsumoRepositorio;
import com.sazon.despensa.repositories.IÍtemDespensaRepositorio;
import com.sazon.despensa.validations.HistorialConsumoValidacion;

@Service
public class HistorialConsumoServicio {

    @Autowired
    private IHistorialConsumoRepositorio historialRepositorio;

    @Autowired
    private HistorialConsumoValidacion validacion;

    @Autowired
    private IÍtemDespensaRepositorio ítemDespensaRepositorio;

    // ---------- Guardar ----------
    public HistorialConsumo guardar(UUID idÍtemDespensa, HistorialConsumo datos) {
        if (datos == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "datos: el cuerpo de la petición es obligatorio");
        }

        // 1) Las 3 validaciones ANTES de guardar
        validacion.validarCantidadConsumida(datos.getCantidadConsumida());
        validacion.validarFechaConsumo(datos.getFechaConsumo());
        validacion.validarNoSuperaElÍtem(idÍtemDespensa, datos.getCantidadConsumida());

        // 2) Cargar el padre y asignarlo con el setter (no llega en el JSON por @JsonBackReference)
        ÍtemDespensa padre = ítemDespensaRepositorio.findById(idÍtemDespensa).get();
        datos.setÍtemDespensa(padre);

        // 3) Guardar
        return historialRepositorio.save(datos);
    }

    // ---------- Consultar ----------
    public HistorialConsumo buscarPorId(UUID id) {
        return historialRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "id: no existe un historial de consumo con id " + id));
    }

    public List<HistorialConsumo> buscarTodos() {
        return historialRepositorio.findAll();
    }

    // ---------- Modificar ----------
    public HistorialConsumo modificar(UUID id, HistorialConsumo datos) {
        // 1) Precargar lo que hay en BD (404 si no existe)
        HistorialConsumo existente = buscarPorId(id);

        if (datos == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "datos: el cuerpo de la petición es obligatorio");
        }

        // 2) Validar y cambiar SOLO lo permitido (nunca el id ni el padre)
        validacion.validarCantidadConsumida(datos.getCantidadConsumida());
        validacion.validarFechaConsumo(datos.getFechaConsumo());
        validacion.validarNoSuperaElÍtem(existente.getÍtemDespensa().getId(),
                datos.getCantidadConsumida());

        existente.setCantidadConsumida(datos.getCantidadConsumida());
        existente.setFechaConsumo(datos.getFechaConsumo());
        existente.setObservación(datos.getObservación());

        // 3) Guardar
        return historialRepositorio.save(existente);
    }

    // ---------- Eliminar ----------
    public boolean eliminar(UUID id) {
        if (!historialRepositorio.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "id: no existe un historial de consumo con id " + id);
        }
        historialRepositorio.deleteById(id);
        return true;
    }

    // ---------- Consultas del repositorio ----------
    public List<HistorialConsumo> buscarPorÍtemDespensaId(UUID idÍtemDespensa) {
        return historialRepositorio.findByÍtemDespensaId(idÍtemDespensa);
    }

    public List<HistorialConsumo> buscarPorFechaConsumoBetween(LocalDate desde, LocalDate hasta) {
        return historialRepositorio.findByFechaConsumoBetween(desde, hasta);
    }

    public List<HistorialConsumo> buscarPorCantidadConsumidaGreaterThan(Double cantidad) {
        return historialRepositorio.findByCantidadConsumidaGreaterThan(cantidad);
    }
}
