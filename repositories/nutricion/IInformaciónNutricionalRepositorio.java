package com.sazon.nutricion.repositories;

import com.example.NutreAppBack2.models.nutricion.InformacionNutricional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IInformaciónNutricionalRepositorio extends JpaRepository<InformacionNutricional, UUID> {

    Optional<InformacionNutricional> findByIdProducto(UUID idProducto);

    List<InformacionNutricional> findByCaloríasLessThanEqual(Double calorías);

    List<InformacionNutricional> findByProteínasGGreaterThanEqual(Double gramos);

    boolean existsByIdProducto(UUID idProducto);
}