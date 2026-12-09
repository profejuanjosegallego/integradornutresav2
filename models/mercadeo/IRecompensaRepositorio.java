package repositories.mercadeo;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import models.mercadeo.Recompensa;

@Repository
public interface IRecompensaRepositorio extends JpaRepository<Recompensa, UUID> {

    List<Recompensa> findByCampañaId(UUID idCampaña);

    List<Recompensa> findByStockGreaterThan(Integer stock);

    List<Recompensa> findByPuntosRequeridosLessThanEqual(Integer puntos);
}