package com.sazon.recetario.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import models.recetario.Receta;

@Repository
public interface IRecetaRepositorio extends JpaRepository<Receta, UUID> {

    // 1. Buscar recetas cuyo título contenga un texto (ignora mayúsculas y minúsculas)
    List<Receta> findByTituloContainingIgnoreCase(String titulo);

    // 2. Buscar recetas con tiempo de preparación menor o igual a N minutos
    List<Receta> findByTiempoPreparacionMinLessThanEqual(Integer minutos);

    // 3. Buscar recetas filtradas por el ID de su categoría (navega la relación categoriaReceta.id)
    List<Receta> findByCategoriaRecetaId(UUID idCategoriaReceta);
}