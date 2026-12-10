package com.sazon.despensa.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import models.despensa.ItemDespensa;

@Repository
public interface IItemDespensaRepositorio extends JpaRepository<ItemDespensa, UUID> {

    List<ItemDespensa> findByDespensaId(UUID idDespensa);

    List<ItemDespensa> findByFechaVencimientoBefore(LocalDate fecha);

    List<ItemDespensa> findByIdProducto(UUID idProducto);

}