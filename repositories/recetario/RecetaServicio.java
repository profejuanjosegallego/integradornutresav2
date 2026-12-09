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

    
    @Autowired
    private ICategoriaRecetaRepositorio categoriaRecetaRepositorio;

    @Autowired
    private IPasoRecetaRepositorio pasoRecetaRepositorio;

    @Autowired
    private IIngredienteRecetaRepositorio ingredienteRecetaRepositorio;

    @Autowired
    private IFotoRecetaRepositorio fotoRecetaRepositorio;

    
    public Receta guardar(UUID idCategoriaReceta, Receta datos) {
    
        recetaValidacion.validarCamposObligatorios(datos);
        recetaValidacion.validarReglasDeNegocio(idCategoriaReceta, datos);
        recetaValidacion.validarDuplicados(datos);

        
        CategoriaReceta categoria = categoriaRecetaRepositorio.findById(idCategoriaReceta).get();
        datos.setCategoriaReceta(categoria);

        
        return recetaRepositorio.save(datos);
    }

    
    public Receta buscarPorId(UUID id) {
        return recetaRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró la receta con ID: " + id));
    }

    
    public List<Receta> buscarTodos() {
        return recetaRepositorio.findAll();
    }

    
   
    public Receta guardar(UUID idCategoriaReceta, Receta datos) {
        // 1. Llamar a las 3 validaciones
        recetaValidacion.validarTitulo(datos.getTitulo());
        recetaValidacion.validarTiempoPreparacionMin(datos.getTiempoPreparacionMin());
        recetaValidacion.validarCategoriaExiste(idCategoriaReceta);

        
        CategoriaReceta categoria = categoriaRecetaRepositorio.findById(idCategoriaReceta).get();
        datos.setCategoriaReceta(categoria);

        
        return recetaRepositorio.save(datos);
    }

    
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
