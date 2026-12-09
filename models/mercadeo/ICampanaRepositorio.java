package models.mercadeo;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.sazon.mercadeo.models.Campana;

@Repository
public interface ICampanaRepositorio extends JpaRepository<Campana, UUID> {
}