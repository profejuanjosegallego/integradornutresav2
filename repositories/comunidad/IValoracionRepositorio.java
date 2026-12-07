package com.sazon.comunidad.repositories; 

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sazon.comunidad.models.Valoracion; 

@Repository
public interface IValoracionRepositorio extends JpaRepository<Valoracion, UUID> {

    List<Valoracion> findByIdReceta(UUID idReceta);

    List<Valoracion> findByPuntuacionGreaterThanEqual(Integer puntuacion);

    List<Valoracion> findByIdUsuario(UUID idUsuario);

}