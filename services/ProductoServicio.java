package com.sazon.catalogo.services;

import com.sazon.catalogo.models.Categoria;
import com.sazon.catalogo.models.Marca;
import com.sazon.catalogo.models.Producto;
import com.sazon.catalogo.repositories.ICategoriaRepositorio;
import com.sazon.catalogo.repositories.IMarcaRepositorio;
import com.sazon.catalogo.repositories.IProductoRepositorio;
import com.sazon.catalogo.validations.ProductoValidacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class ProductoServicio {

    @Autowired
    private IProductoRepositorio productoRepositorio;

    @Autowired
    private ICategoriaRepositorio categoriaRepositorio;

    @Autowired
    private IMarcaRepositorio marcaRepositorio;

    @Autowired
    private ProductoValidacion productoValidacion;

    public Producto guardar(UUID idCategoria, UUID idMarca, Producto datos) {
        // 1. Llamar a las 3 validaciones ANTES de guardar (ajusta los nombres si varían en tu clase)
        productoValidacion.validarFormato(datos);
        productoValidacion.validarObligatorios(datos);
        productoValidacion.validarReglasNegocio(idCategoria, idMarca, datos);

        // 2. Cargar cada padre con el repositorio del compañero y asignarlo con su setter
        Categoria categoria = categoriaRepositorio.findById(idCategoria).get();
        Marca marca = marcaRepositorio.findById(idMarca).get();

        datos.setCategoria(categoria); // Usa setCategoría(...) si tu entidad lo tiene con tilde
        datos.setMarca(marca);

        // 3. Guardar en base de datos
        return productoRepositorio.save(datos);
    }

    public Producto buscarPorId(UUID id) {
        return productoRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado con id: " + id));
    }

    public List<Producto> buscarTodos() {
        return productoRepositorio.findAll();
    }

    public Producto modificar(UUID id, Producto datos) {
        // Paso 1: Precargar lo que existe en BD (lanza 404 si no existe)
        Producto existente = buscarPorId(id);

        // Paso 2: Validar y cambiar SOLO los atributos modificables (nunca id ni padres)
        productoValidacion.validarFormato(datos);
        productoValidacion.validarObligatorios(datos);

        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion()); // Ajusta según los atributos reales de tu entidad Producto
        existente.setPrecioReferencia(datos.getPrecioReferencia());
        existente.setActivo(datos.getActivo());

        // Paso 3: Volver a guardar
        return productoRepositorio.save(existente);
    }

    public boolean eliminar(UUID id) {
        if (!productoRepositorio.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No se puede eliminar. Producto no encontrado con id: " + id);
        }
        productoRepositorio.deleteById(id);
        return true;
    }

    // --- Consultas derivadas expuestas desde el repositorio ---

    public List<Producto> buscarPorNombreContainingIgnoreCase(String nombre) {
        return productoRepositorio.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Producto> buscarPorPrecioReferenciaBetween(Double minimo, Double maximo) {
        return productoRepositorio.findByPrecioReferenciaBetween(minimo, maximo);
    }

    public List<Producto> buscarPorMarcaIdAndActivoTrue(UUID idMarca) {
        return productoRepositorio.findByMarcaIdAndActivoTrue(idMarca);
    }
}