package repositories.recetario;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sazon.recetario.model.PasoReceta;

@Repository
public interface IPasoRecetaRepositorio extends JpaRepository<PasoReceta, UUID> {

    
    List<PasoReceta> findByRecetaIdOrderByNumeroPasoAsc(UUID idReceta);

    
    List<PasoReceta> findByInstruccionContainingIgnoreCase(String texto);

    
    List<PasoReceta> findByDuracionMinGreaterThan(Integer minutos);

    
    boolean existsByRecetaIdAndNumeroPaso(UUID idReceta, Integer numeroPaso);
}