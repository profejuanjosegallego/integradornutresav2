package com.sazon.despensa.repositories;

import com.sazon.despensa.models.Sugerencia;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ISugerenciaRepositorio extends JpaRepository<Sugerencia, UUID> {

    List<Sugerencia> findByDespensaIdOrderByPorcentajeCoincidenciaDesc(UUID idDespensa);

    List<Sugerencia> findByAceptadaTrue();

    List<Sugerencia> findByPorcentajeCoincidenciaGreaterThanEqual(Double porcentaje);
}
