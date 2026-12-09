package com.example.NutreAppBack2.repositories.recetario;

import com.example.NutreAppBack2.models.recetario.CategoriaReceta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ICategoriaRecetaRepositorio extends JpaRepository<CategoriaReceta, UUID> {

    List<CategoriaReceta> findByNombreContainingIgnoreCase(String nombre);

    List<CategoriaReceta> findByActivaTrue();

    List<CategoriaReceta> findByIdUsuarioCreador(UUID idUsuarioCreador);

    boolean existsByNombreIgnoreCase(String nombre);

}
