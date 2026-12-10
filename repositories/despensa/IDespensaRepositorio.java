package com.sazon.despensa.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import models.despensa.Despensa;

@Repository
public interface IDespensaRepositorio extends JpaRepository<Despensa, UUID> {

    List<Despensa> findByIdUsuario(UUID idUsuario);

    List<Despensa> findByIdUsuarioAndActivaTrue(UUID idUsuario);

    List<Despensa> findByFechaCreaciónBetween(LocalDate desde, LocalDate hasta);

}