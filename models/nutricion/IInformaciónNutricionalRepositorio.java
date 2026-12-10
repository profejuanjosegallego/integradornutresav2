package com.sazon.nutricion.repositories;

import com.sazon.nutricion.models.InformaciónNutricional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IInformaciónNutricionalRepositorio extends JpaRepository<InformaciónNutricional, UUID> {

    Optional<InformaciónNutricional> findByIdProducto(UUID idProducto);

    List<InformaciónNutricional> findByCaloríasLessThanEqual(Double calorías);

    List<InformaciónNutricional> findByProteínasGGreaterThanEqual(Double gramos);
}