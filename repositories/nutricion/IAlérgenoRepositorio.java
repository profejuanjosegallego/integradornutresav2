package com.sazon.nutricion.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.NutreAppBack2.models.nutricion.Alergeno;
import com.example.NutreAppBack2.models.nutricion.helpers.NivelRiesgo;

@Repository
public interface IAlérgenoRepositorio extends JpaRepository<Alergeno, UUID> {

    List<Alergeno> findByNombreContainingIgnoreCase(String nombre);

    List<Alergeno> findByNivelRiesgo(NivelRiesgo nivelRiesgo);

    List<Alergeno> findByActivoTrue();

    boolean existsByNombreIgnoreCase(String nombre);
}
