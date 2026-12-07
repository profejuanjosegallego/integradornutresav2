package com.sazon.comunidad.repositories;

import com.sazon.comunidad.models.Colección;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IColecciónRepositorio extends JpaRepository<Colección, UUID> {

    List<Colección> findByIdUsuario(UUID idUsuario);

    List<Colección> findByPúblicaTrue();

    List<Colección> findByNombreContainingIgnoreCase(String nombre);

    boolean existsByIdUsuarioAndNombreIgnoreCase(UUID idUsuario, String nombre);
}
