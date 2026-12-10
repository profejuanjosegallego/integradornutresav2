package repositories.catalogo;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import models.catalogo.Categoría;

@Repository
public interface ICategoríaRepositorio extends JpaRepository<Categoría, UUID> {

    // 1. Categorías cuyo nombre contenga el texto, sin importar mayúsculas
    List<Categoría> findByNombreContainingIgnoreCase(String nombre);

    // 2. Solo las categorías activas
    List<Categoría> findByActivaTrue();

    // 3. Categorías que creó un usuario
    List<Categoría> findByIdUsuarioCreador(UUID idUsuarioCreador);

    // De apoyo para la validación de nombre repetido (HU V02), no cuenta dentro de las 3
    boolean existsByNombreIgnoreCase(String nombre);
}