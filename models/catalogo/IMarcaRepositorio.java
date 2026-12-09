package com.sazon.catalogo.repositories;

import com.sazon.catalogo.models.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IMarcaRepositorio extends JpaRepository<Marca, UUID> {

    Optional<Marca> findByNombreIgnoreCase(String nombre);

    List<Marca> findByPaisOrigen(String paisOrigen);

    List<Marca> findByActivaTrueOrderByNombreAsc();

    boolean existsByNombreIgnoreCase(String nombre);
}