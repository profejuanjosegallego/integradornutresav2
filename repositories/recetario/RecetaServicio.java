package com.sazon.recetario.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.recetario.model.CategoriaReceta;
import com.sazon.recetario.model.Receta;
import com.sazon.recetario.repositories.ICategoriaRecetaRepositorio;
import com.sazon.recetario.repositories.IFotoRecetaRepositorio;
import com.sazon.recetario.repositories.IIngredienteRecetaRepositorio;
import com.sazon.recetario.repositories.IPasoRecetaRepositorio;
import com.sazon.recetario.repositories.IRecetaRepositorio;
import com.sazon.recetario.validations.RecetaValidacion;

@Service
public class RecetaServicio {

    @Autowired
    private IRecetaRepositorio recetaRepositorio;

    @Autowired
    private RecetaValidacion recetaValidacion;

    // Repositorios de los compañeros con quienes tienes relación
    @Autowired
    private ICategoriaRecetaRepositorio categoriaRecetaRepositorio;

    @Autowired
    private IPasoRecetaRepositorio pasoRecetaRepositorio;

    @Autowired
    private IIngredienteRecetaRepositorio ingredienteRecetaRepositorio;

    @Autowired
    private IFotoRecetaRepositorio fotoRecetaRepositorio;

    // Guardar una nueva receta asociándola a su CategoriaReceta padre
    public Receta guardar(UUID idCategoriaReceta, Receta datos) {
        // 1. Llamar a las 3 validaciones (incluye validar que exista el padre)
        recetaValidacion.validarCamposObligatorios(datos);
        recetaValidacion.validarReglasDeNegocio(idCategoriaReceta, datos);
        recetaValidacion.validarDuplicados(datos);

        // 2. Cargar la entidad padre y asignarla a la receta
        CategoriaReceta categoria = categoriaRecetaRepositorio.findById(idCategoriaReceta).get();
        datos.setCategoriaReceta(categoria);

        // 3. Guardar en base de datos
        return recetaRepositorio.save(datos);
    }

    // Buscar una receta por ID o lanzar error 404 si no existe
    public Receta buscarPorId(UUID id) {
        return recetaRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró la receta con ID: " + id));
    }

    // Listar todas las recetas
    public List<Receta> buscarTodos() {
        return recetaRepositorio.findAll();
    }

    // Modificar solo los atributos editables (nunca el ID ni la categoría padre)
    public Receta modificar(UUID id, Receta datos) {
        // 1. Buscar la receta existente (lanza 404 si no existe)
        Receta recetaExistente = buscarPorId(id);

        // 2. Validar los nuevos datos
        recetaValidacion.validarCamposObligatorios(datos);
        recetaValidacion.validarReglasDeNegocio(recetaExistente.getCategoriaReceta().getId(), datos);

        // 3. Actualizar únicamente los atributos modificables
        recetaExistente.setTitulo(datos.getTitulo());
        recetaExistente.setDescripcion(datos.getDescripcion());
        recetaExistente.setTiempoPreparacionMin(datos.getTiempoPreparacionMin());
        recetaExistente.setPorciones(datos.getPorciones());

        // 4. Guardar cambios
        return recetaRepositorio.save(recetaExistente);
    }

    // Eliminar una receta por ID (lanza 404 si no existe)
    public boolean eliminar(UUID id) {
        Receta recetaExistente = buscarPorId(id);
        recetaRepositorio.delete(recetaExistente);
        return true;
    }

    // Consultas personalizadas delegadas al repositorio
    public List<Receta> buscarPorTituloContainingIgnoreCase(String titulo) {
        return recetaRepositorio.findByTituloContainingIgnoreCase(titulo);
    }

    public List<Receta> buscarPorTiempoPreparacionMinLessThanEqual(Integer minutos) {
        return recetaRepositorio.findByTiempoPreparacionMinLessThanEqual(minutos);
    }

    public List<Receta> buscarPorCategoriaRecetaId(UUID idCategoriaReceta) {
        return recetaRepositorio.findByCategoriaRecetaId(idCategoriaReceta);
    }
}
