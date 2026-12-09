package com.sazon.catalogo.repositories;

import com.sazon.catalogo.models.Presentación;
import com.sazon.catalogo.models.enums.UnidadMedida; // Ajusta este import si tu enum está en otro subpaquete
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface IPresentaciónRepositorio extends JpaRepository<Presentación, UUID> {

    List<Presentación> findByProductoId(UUID idProducto);

    List<Presentación> findByUnidadMedida(UnidadMedida unidadMedida);

    List<Presentación> findByPrecioLessThanEqualOrderByPrecioAsc(Double precio);

}