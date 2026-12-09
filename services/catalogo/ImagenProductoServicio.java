package com.sazon.services.catalogo;

import com.sazon.models.catalogo.ImagenProducto;
import com.sazon.repositories.catalogo.IImagenProductoRepositorio;
import com.sazon.validations.catalogo.ImagenProductoValidacion;
import com.sazon.models.catalogo.Producto;
import com.sazon.repositories.catalogo.IProductoRepositorio;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ImagenProductoServicio {

    @Autowired
    private IImagenProductoRepositorio imagenProductoRepositorio;

    @Autowired
    private ImagenProductoValidacion imagenProductoValidacion;

   
    @Autowired
    private IProductoRepositorio productoRepositorio;

    public ImagenProducto guardar(UUID idProducto, ImagenProducto datos) {
        
        this.imagenProductoValidacion.validarCamposObligatorios(datos);
        this.imagenProductoValidacion.validarFormato(datos);
        this.imagenProductoValidacion.validarNegocio(idProducto, datos);

    
        return this.imagenProductoRepositorio.save(datos);
    }

    public ImagenProducto buscarPorId(UUID id) {
        return this.imagenProductoRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró la imagen de producto con el id: " + id
                ));
    }

    public List<ImagenProducto> buscarTodos() {
        return this.imagenProductoRepositorio.findAll();
    }

    public ImagenProducto modificar(UUID id, ImagenProducto datos) {
        
        ImagenProducto imagenExistente = this.imagenProductoRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No se encontró la imagen de producto con el id: " + id
                ));

        
        this.imagenProductoValidacion.validarCamposObligatorios(datos);
        this.imagenProductoValidacion.validarFormato(datos);

        imagenExistente.setUrl(datos.getUrl());
        imagenExistente.setTextoAlternativo(datos.getTextoAlternativo());
        imagenExistente.setEsPrincipal(datos.getEsPrincipal());
        imagenExistente.setOrden(datos.getOrden());

       
        return this.imagenProductoRepositorio.save(imagenExistente);
    }

    public boolean eliminar(UUID id) {
        if (!this.imagenProductoRepositorio.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró la imagen de producto con el id: " + id
            );
        }
        this.imagenProductoRepositorio.deleteById(id);
        return true;
    }

    
    public List<ImagenProducto> buscarPorProductoIdOrderByOrdenAsc(UUID idProducto) {
        return this.imagenProductoRepositorio.findByProductoIdOrderByOrdenAsc(idProducto);
    }

    public Optional<ImagenProducto> buscarPorProductoIdAndEsPrincipalTrue(UUID idProducto) {
        return this.imagenProductoRepositorio.findByProductoIdAndEsPrincipalTrue(idProducto);
    }

    public List<ImagenProducto> buscarPorTextoAlternativoContainingIgnoreCase(String texto) {
        return this.imagenProductoRepositorio.findByTextoAlternativoContainingIgnoreCase(texto);
    }
}
