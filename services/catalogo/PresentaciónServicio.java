package com.sazon.catalogo.services;

import com.sazon.catalogo.models.Presentación;
import com.sazon.catalogo.models.Producto;
import com.sazon.catalogo.models.enums.UnidadMedida; 
import com.sazon.catalogo.repositories.IPresentaciónRepositorio;
import com.sazon.catalogo.repositories.IProductoRepositorio;
import com.sazon.catalogo.validations.PresentaciónValidacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class PresentaciónServicio {

    @Autowired
    private IPresentaciónRepositorio presentacionRepositorio;

    @Autowired
    private PresentaciónValidacion presentacionValidacion;

    @Autowired
    private IProductoRepositorio productoRepositorio;

    public Presentación guardar(UUID idProducto, Presentación datos) {
        if (datos == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El cuerpo de la solicitud con los datos de la presentación es obligatorio."
            );
        }

        // 1. Ejecutar las 3 validaciones antes de guardar
        presentacionValidacion.validarProductoExiste(idProducto);
        presentacionValidacion.validarContenidoNeto(datos.getContenidoNeto());
        presentacionValidacion.validarPrecio(datos.getPrecio());

        // 2. Cargar el padre desde el repositorio del compañero y asignarlo
        Producto productoPadre = productoRepositorio.findById(idProducto).get();
        datos.setProducto(productoPadre);

        // 3. Persistir en base de datos
        return presentacionRepositorio.save(datos);
    }

    public Presentación buscarPorId(UUID id) {
        if (id == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El id de la presentación es obligatorio."
            );
        }
        return presentacionRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró ninguna presentación con el id: " + id
                ));
    }

    public List<Presentación> buscarTodos() {
        return presentacionRepositorio.findAll();
    }

    public Presentación modificar(UUID id, Presentación datos) {
        if (datos == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Los datos a modificar de la presentación son obligatorios."
            );
        }

        // 1. Buscar la presentación existente (lanza 404 si no existe)
        Presentación presentacionExistente = buscarPorId(id);

        // 2. Validar y actualizar SOLO los atributos modificables (nunca id ni producto)
        if (datos.getContenidoNeto() != null) {
            presentacionValidacion.validarContenidoNeto(datos.getContenidoNeto());
            presentacionExistente.setContenidoNeto(datos.getContenidoNeto());
        }

        if (datos.getPrecio() != null) {
            presentacionValidacion.validarPrecio(datos.getPrecio());
            presentacionExistente.setPrecio(datos.getPrecio());
        }

        if (datos.getUnidadMedida() != null) {
            presentacionExistente.setUnidadMedida(datos.getUnidadMedida());
        }

        if (datos.getEstado() != null) {
            presentacionExistente.setEstado(datos.getEstado());
        }

        // 3. Guardar cambios
        return presentacionRepositorio.save(presentacionExistente);
    }

    public boolean eliminar(UUID id) {
        // Verifica existencia primero (lanza 404 si no existe)
        Presentación presentacionExistente = buscarPorId(id);
        presentacionRepositorio.deleteById(presentacionExistente.getId());
        return true;
    }

    // Consultas personalizadas expuestas desde el repositorio

    public List<Presentación> buscarPorProductoId(UUID idProducto) {
        return presentacionRepositorio.findByProductoId(idProducto);
    }

    public List<Presentación> buscarPorUnidadMedida(UnidadMedida unidadMedida) {
        return presentacionRepositorio.findByUnidadMedida(unidadMedida);
    }

    public List<Presentación> buscarPorPrecioLessThanEqualOrderByPrecioAsc(Double precio) {
        return presentacionRepositorio.findByPrecioLessThanEqualOrderByPrecioAsc(precio);
    }
}