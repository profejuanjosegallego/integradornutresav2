package com.example.NutreAppBack2.repositories.comunidad;

import com.example.NutreAppBack2.models.comunidad.Favorito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IFavoritoRepositorio extends JpaRepository<Favorito, UUID> {

    List<Favorito> findByIdUsuario(UUID idUsuario);

    List<Favorito> findByColecciónId(UUID idColección);

    Optional<Favorito> findByIdUsuarioAndIdReceta(UUID idUsuario, UUID idReceta);
}