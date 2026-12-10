package com.sazon.despensa.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import models.despensa.ItemDespensa;
import repositories.despensa.IDespensaRepositorio;
import repositories.despensa.IItemDespensaRepositorio;
import validations.despensa.ItemDespensaValidacion;

@Service
public class ItemDespensaServicio {

    @Autowired
    private IItemDespensaRepositorio itemDespensaRepositorio;

    @Autowired
    private ItemDespensaValidacion itemDespensaValidacion;

    @Autowired
    private IDespensaRepositorio despensaRepositorio;

    // 1. Guardar nuevo item validando formato y negocio
    public ItemDespensa guardar(UUID idDespensa, ItemDespensa datos) {
        itemDespensaValidacion.validarDespensaActiva(idDespensa);
        itemDespensaValidacion.validarCantidad(datos.getCantidad());
        itemDespensaValidacion.validarFechaVencimiento(datos.getFechaVencimiento());

        // Pendiente para cuando se agregue la relacion @ManyToOne con Despensa:
        // datos.setDespensa(despensaRepositorio.findById(idDespensa).get());

        return itemDespensaRepositorio.save(datos);
    }

    // 2. Buscar por ID (404 si no existe)
    public ItemDespensa buscarPorId(UUID id) {
        Optional<ItemDespensa> itemEncontrado = itemDespensaRepositorio.findById(id);

        if (itemEncontrado.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro un item de despensa con el id '" + id + "'.");
        }

        return itemEncontrado.get();
    }

    // 3. Buscar todos
    public List<ItemDespensa> buscarTodos() {
        return itemDespensaRepositorio.findAll();
    }

    // 4. Modificar (precarga BD, valida, actualiza solo campos permitidos y guarda)
    public ItemDespensa modificar(UUID id, ItemDespensa datos) {
        ItemDespensa itemExistente = buscarPorId(id);

        itemDespensaValidacion.validarCantidad(datos.getCantidad());
        itemDespensaValidacion.validarFechaVencimiento(datos.getFechaVencimiento());

        itemExistente.setNombre(datos.getNombre());
        itemExistente.setCantidad(datos.getCantidad());
        itemExistente.setUnidadMedida(datos.getUnidadMedida());
        itemExistente.setCategoria(datos.getCategoria());
        itemExistente.setFechaIngreso(datos.getFechaIngreso());
        itemExistente.setFechaVencimiento(datos.getFechaVencimiento());
        itemExistente.setDisponible(datos.getDisponible());
        itemExistente.setIdProducto(datos.getIdProducto());

        return itemDespensaRepositorio.save(itemExistente);
    }

    // 5. Eliminar (404 si no existe)
    public boolean eliminar(UUID id) {
        ItemDespensa itemExistente = buscarPorId(id);
        itemDespensaRepositorio.deleteById(itemExistente.getId());
        return true;
    }

    // 6. Consultas personalizadas del repositorio
    public List<ItemDespensa> buscarPorDespensaId(UUID idDespensa) {
        return itemDespensaRepositorio.findByDespensaId(idDespensa);
    }

    public List<ItemDespensa> buscarPorFechaVencimientoBefore(LocalDate fecha) {
        return itemDespensaRepositorio.findByFechaVencimientoBefore(fecha);
    }

    public List<ItemDespensa> buscarPorIdProducto(UUID idProducto) {
        return itemDespensaRepositorio.findByIdProducto(idProducto);
    }

}