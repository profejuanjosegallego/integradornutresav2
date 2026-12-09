package com.sazon.repositories.catalogo;

import com.sazon.models.catalogo.ImagenProducto;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IImagenProductoRepositorio extends JpaRepository<ImagenProducto, UUID> {

    List<ImagenProducto> findByProductoIdOrderByOrdenAsc(UUID idProducto);

    Optional<ImagenProducto> findByProductoIdAndEsPrincipalTrue(UUID idProducto);

    List<ImagenProducto> findByTextoAlternativoContainingIgnoreCase(String texto);

    boolean existsByProductoIdAndEsPrincipalTrue(UUID idProducto);

}