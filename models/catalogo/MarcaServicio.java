package com.sazon.catalogo.services;

import com.sazon.catalogo.models.Marca;
import com.sazon.catalogo.repositories.IMarcaRepositorio;
import com.sazon.catalogo.validations.MarcaValidacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MarcaServicio {

    @Autowired
    private IMarcaRepositorio marcaRepositorio;

    @Autowired
    private MarcaValidacion marcaValidacion;

    public Marca guardar(Marca datos) {
        if (datos == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Los datos de la marca son obligatorios.");
        }
        marcaValidacion.validarNombre(datos.getNombre());
        marcaValidacion.validarUrlLogo(datos.getUrlLogo());
        marcaValidacion.validarNombreNoRepetido(datos.getNombre());

        return marcaRepositorio.save(datos);
    }

    public Marca buscarPorId(UUID id) {
        return marcaRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró ninguna marca con el ID: " + id
                ));
    }

    public List<Marca> buscarTodos() {
        return marcaRepositorio.findAll();
    }

    public Marca modificar(UUID id, Marca datos) {
        // 1. Buscar la marca existente (lanza 404 si no existe)
        Marca marcaExistente = buscarPorId(id);

        if (datos == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Los datos a modificar son obligatorios.");
        }

        // 2. Validar y actualizar solo los atributos permitidos (nunca el id ni relaciones padre)
        if (datos.getNombre() != null) {
            marcaValidacion.validarNombre(datos.getNombre());
            // Solo validar nombre repetido si cambió respecto al nombre actual
            if (!marcaExistente.getNombre().equalsIgnoreCase(datos.getNombre().trim())) {
                marcaValidacion.validarNombreNoRepetido(datos.getNombre());
            }
            marcaExistente.setNombre(datos.getNombre().trim());
        }

        if (datos.getDescripcion() != null) {
            marcaExistente.setDescripcion(datos.getDescripcion());
        }

        if (datos.getPaisOrigen() != null) {
            marcaExistente.setPaisOrigen(datos.getPaisOrigen());
        }

        if (datos.getUrlLogo() != null) {
            marcaValidacion.validarUrlLogo(datos.getUrlLogo());
            marcaExistente.setUrlLogo(datos.getUrlLogo().trim());
        }

        if (datos.getActiva() != null) {
            marcaExistente.setActiva(datos.getActiva());
        }

        // 3. Guardar cambios sobre la entidad precargada
        return marcaRepositorio.save(marcaExistente);
    }

    public boolean eliminar(UUID id) {
        Marca marcaExistente = buscarPorId(id);
        marcaRepositorio.delete(marcaExistente);
        return true;
    }

    public Optional<Marca> buscarPorNombreIgnoreCase(String nombre) {
        return marcaRepositorio.findByNombreIgnoreCase(nombre);
    }

    public List<Marca> buscarPorPaisOrigen(String paisOrigen) {
        return marcaRepositorio.findByPaisOrigen(paisOrigen);
    }

    public List<Marca> buscarPorActivaTrueOrderByNombreAsc() {
        return marcaRepositorio.findByActivaTrueOrderByNombreAsc();
    }
}