package com.sazon.nutricion.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sazon.nutricion.models.PerfilAlimentario;
import com.sazon.nutricion.models.helpers.TipoDieta;

@Repository
public interface IPerfilAlimentarioRepositorio extends JpaRepository<PerfilAlimentario, UUID> {

    // Consultas prefabricadas (BUSCAR)

    //1. Buscar el perfil de un usuario (un usuario tiene un solo perfil)
    Optional<PerfilAlimentario> findByIdUsuario(UUID idUsuario);

    //2. Buscar los perfiles que tienen un tipo de dieta
    List<PerfilAlimentario> findByTipoDieta(TipoDieta tipoDieta);

    //3. Buscar los perfiles cuyas calorías diarias estén entre un mínimo y un máximo
    List<PerfilAlimentario> findByCaloriasDiariasBetween(Integer minimo, Integer maximo);

    // La usa la validación de negocio (no es una de las 3 consultas de la HU)
    Boolean existsByIdUsuario(UUID idUsuario);

}
