package com.example.NutreAppBack2.services.recetario;

import com.example.NutreAppBack2.models.recetario.CategoriaReceta;
import com.example.NutreAppBack2.repositories.recetario.ICategoriaRecetaRepositorio;
import com.example.NutreAppBack2.validations.recetario.CategoriaRecetaValidacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class CategoriaRecetaServicio {

    @Autowired
    private ICategoriaRecetaRepositorio repositorio;

    @Autowired
    private CategoriaRecetaValidacion validacion;

    public CategoriaReceta guardar(CategoriaReceta datos) {
        validacion.validarNombre(datos.getNombre());
        validacion.validarDescripcion(datos.getDescripcion());
        validacion.validarNombreNoRepetido(datos.getNombre());
        return repositorio.save(datos);
    }

    public CategoriaReceta buscarPorId(UUID id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "La categoria de receta no existe"));
    }

    public List<CategoriaReceta> buscarTodos() {
        return repositorio.findAll();
    }

    public CategoriaReceta modificar(UUID id, CategoriaReceta datos) {
        CategoriaReceta existente = buscarPorId(id);

        validacion.validarNombre(datos.getNombre());
        validacion.validarDescripcion(datos.getDescripcion());
        if (!existente.getNombre().equalsIgnoreCase(datos.getNombre())) {
            validacion.validarNombreNoRepetido(datos.getNombre());
        }

        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setActiva(datos.getActiva());

        return repositorio.save(existente);
    }

    public boolean eliminar(UUID id) {
        buscarPorId(id);
        repositorio.deleteById(id);
        return true;
    }

    public List<CategoriaReceta> buscarPorNombreContainingIgnoreCase(String nombre) {
        return repositorio.findByNombreContainingIgnoreCase(nombre);
    }

    public List<CategoriaReceta> buscarPorActivaTrue() {
        return repositorio.findByActivaTrue();
    }

    public List<CategoriaReceta> buscarPorIdUsuarioCreador(UUID idUsuarioCreador) {
        return repositorio.findByIdUsuarioCreador(idUsuarioCreador);
    }

}
