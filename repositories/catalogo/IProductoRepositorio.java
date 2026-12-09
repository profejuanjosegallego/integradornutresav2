package com.sazon.catalogo.repositories;

import com.sazon.catalogo.models.Producto; // Ajusta el paquete si tus entidades están en .entities o .domain
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface IProductoRepositorio extends JpaRepository<Producto, UUID> {

    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    List<Producto> findByPrecioReferenciaBetween(Double minimo, Double maximo);

    List<Producto> findByMarcaIdAndActivoTrue(UUID idMarca);

}