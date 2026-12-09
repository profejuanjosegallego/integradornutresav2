package com.sazon.recetario.services;

import com.sazon.recetario.models.FotoReceta;
import com.sazon.recetario.models.Receta;
import com.sazon.recetario.repositories.IFotoRecetaRepositorio;
import com.sazon.recetario.repositories.IRecetaRepositorio;
import com.sazon.recetario.validations.FotoRecetaValidacion;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class FotoRecetaServicio {

    @Autowired
    private IFotoRecetaRepositorio fotoRecetaRepositorio;

    @Autowired
    private IRecetaRepositorio recetaRepositorio;

    @Autowired
    private FotoRecetaValidacion fotoRecetaValidacion;

    public FotoReceta guardar(UUID idReceta, FotoReceta datos) {
        if (datos == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
            );
        }

        fotoRecetaValidacion.validarUrl(datos.getUrl());
        fotoRecetaValidacion.validarDescripcion(datos.getDescripcion());
        fotoRecetaValidacion.validarUnaSolaPortada(idReceta, datos.getEsPortada());

        Receta receta = recetaRepositorio.findById(idReceta)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
            ));

        FotoReceta nuevaFoto = new FotoReceta();
        nuevaFoto.setUrl(datos.getUrl().trim());
        nuevaFoto.setDescripcion(datos.getDescripcion());
        nuevaFoto.setEsPortada(Boolean.TRUE.equals(datos.getEsPortada()));
        nuevaFoto.setReceta(receta);

        return fotoRecetaRepositorio.save(nuevaFoto);
    }

    public FotoReceta buscarPorId(UUID id) {
        return fotoRecetaRepositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
            ));
    }

    public List<FotoReceta> listarTodas() {
        return fotoRecetaRepositorio.findAll();
    }

    public FotoReceta modificar(UUID id, FotoReceta datos) {
        FotoReceta existente = buscarPorId(id);

        if (datos == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
            );
        }

        if (datos.getUrl() != null) {
            fotoRecetaValidacion.validarUrl(datos.getUrl());
            existente.setUrl(datos.getUrl().trim());
        }

        if (datos.getDescripcion() != null) {
            fotoRecetaValidacion.validarDescripcion(datos.getDescripcion());
            existente.setDescripcion(datos.getDescripcion());
        }

        if (datos.getEsPortada() != null) {
            UUID idRecetaActual = existente.getReceta() != null ? existente.getReceta().getId() : null;
            if (Boolean.TRUE.equals(datos.getEsPortada()) && !Boolean.TRUE.equals(existente.getEsPortada()) && idRecetaActual != null) {
                fotoRecetaValidacion.validarUnaSolaPortada(idRecetaActual, true);
            }
            existente.setEsPortada(datos.getEsPortada());
        }

        return fotoRecetaRepositorio.save(existente);
    }

    public void eliminar(UUID id) {
        FotoReceta existente = buscarPorId(id);
        fotoRecetaRepositorio.deleteById(existente.getId());
    }

    public List<FotoReceta> buscarPorRecetaId(UUID idReceta) {
        return fotoRecetaRepositorio.findByRecetaId(idReceta);
    }

    public Optional<FotoReceta> buscarPortadaPorRecetaId(UUID idReceta) {
        return fotoRecetaRepositorio.findByRecetaIdAndEsPortadaTrue(idReceta);
    }

    public List<FotoReceta> buscarPorDescripcion(String texto) {
        return fotoRecetaRepositorio.findByDescripcionContainingIgnoreCase(texto);
    }
}