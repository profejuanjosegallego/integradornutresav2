package com.sazon.catalogo.validations;

import com.sazon.catalogo.repositories.IProductoRepositorio; // Ajusta el nombre si tu repositorio de Producto se llama distinto
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Component
public class PresentaciónValidacion {

    private final IProductoRepositorio productoRepositorio;

    @Autowired
    public PresentaciónValidacion(IProductoRepositorio productoRepositorio) {
        this.productoRepositorio = productoRepositorio;
    }

    public void validarContenidoNeto(Double contenidoNeto) {
        if (contenidoNeto == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'contenidoNeto' es obligatorio y no puede ser nulo."
            );
        }
        if (contenidoNeto <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'contenidoNeto' debe ser mayor que 0 (valor recibido: " + contenidoNeto + ")."
            );
        }
    }

    public void validarPrecio(Double precio) {
        if (precio == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'precio' es obligatorio y no puede ser nulo."
            );
        }
        if (precio <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'precio' debe ser mayor que 0 (valor recibido: " + precio + ")."
            );
        }
    }

    public void validarProductoExiste(UUID idProducto) {
        if (idProducto == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'idProducto' es obligatorio y no puede ser nulo."
            );
        }
        if (!productoRepositorio.existsById(idProducto)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo 'idProducto' no corresponde a ningún producto existente (id recibido: " + idProducto + ")."
            );
        }
    }
}