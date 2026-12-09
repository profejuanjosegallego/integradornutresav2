package com.sazon.validations.catalogo;

import com.sazon.repositories.catalogo.IImagenProductoRepositorio;
import com.sazon.repositories.catalogo.IProductoRepositorio;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class ImagenProductoValidacion {

    @Autowired
    private IImagenProductoRepositorio imagenProductoRepositorio;

   
     @Autowired
     private IProductoRepositorio productoRepositorio;

    public void validarUrl(String url) {
        if (url == null || url.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La URL de la imagen es obligatoria y no puede estar vacía."
            );
        }

        String urlNormalizada = url.trim().toLowerCase();
        if (!urlNormalizada.startsWith("http://") && !urlNormalizada.startsWith("https://")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La URL de la imagen debe comenzar por http:// o https://."
            );
        }
    }

    public void validarOrden(Integer orden) {
        if (orden == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El orden de la imagen es obligatorio."
            );
        }

        if (orden < 1 || orden > 20) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El orden de la imagen debe estar entre 1 y 20."
            );
        }
    }

    public void validarUnaSolaPrincipal(UUID idProducto, Boolean esPrincipal) {
        if (idProducto == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El id del producto es obligatorio para validar la imagen."
            );
        }

        if (esPrincipal == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El campo esPrincipal es obligatorio y debe ser true o false."
            );
        }

       
        if (!this.productoRepositorio.existsById(idProducto)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No existe un producto registrado con el id: " + idProducto
            );
        }
        */

        if (esPrincipal && this.imagenProductoRepositorio.existsByProductoIdAndEsPrincipalTrue(idProducto)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El producto ya tiene una imagen principal asignada."
            );
        }
    }
}