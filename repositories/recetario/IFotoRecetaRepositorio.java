package repositories.recetario;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import models.recetario.FotoReceta;

@Repository
public interface IFotoRecetaRepositorio extends JpaRepository<FotoReceta, UUID> {

    List<FotoReceta> findByRecetaId(UUID idReceta);

    Optional<FotoReceta> findByRecetaIdAndEsPortadaTrue(UUID idReceta);

    List<FotoReceta> findByDescripcionContainingIgnoreCase(String texto);

    boolean existsByRecetaIdAndEsPortadaTrue(UUID idReceta);
}