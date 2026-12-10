package com.example.NutreAppBack2.services.comunidad;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.NutreAppBack2.models.comunidad.Favorito;
import com.example.NutreAppBack2.repositories.comunidad.IFavoritoRepositorio;
import com.example.NutreAppBack2.repositories.comunidad.IColecciónRepositorio;
import com.example.NutreAppBack2.validations.comunidad.FavoritoValidacion;

@Service
public class FavoritoServicio {

    @Autowired
    private IFavoritoRepositorio favoritoRepositorio;

    @Autowired
    private FavoritoValidacion favoritoValidacion;

    @Autowired
    private IColecciónRepositorio colecciónRepositorio;

    public Favorito guardar(UUID idColección, Favorito datos) {

        favoritoValidacion.validarNota(datos.getNota());
        favoritoValidacion.validarFechaAgregado(datos.getFechaAgregado());
        favoritoValidacion.validarNoRepetido(
            datos.getIdUsuario(),
            datos.getIdReceta(),
            idColección
        );

        if (idColección != null) {
            datos.setColección(colecciónRepositorio.findById(idColección).get());
        }

        return favoritoRepositorio.save(datos);
    }

    public Favorito buscarPorId(UUID id) {
        return favoritoRepositorio.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Favorito no encontrado"
            ));
    }

    public List<Favorito> buscarTodos() {
        return favoritoRepositorio.findAll();
    }

    public Favorito modificar(UUID id, Favorito datos) {

        Favorito existente = buscarPorId(id);

        favoritoValidacion.validarNota(datos.getNota());

        if (datos.getFechaAgregado() != null) {
            favoritoValidacion.validarFechaAgregado(datos.getFechaAgregado());
            existente.setFechaAgregado(datos.getFechaAgregado());
        }

        UUID nuevoIdUsuario = datos.getIdUsuario() != null
            ? datos.getIdUsuario() : existente.getIdUsuario();

        UUID nuevoIdReceta = datos.getIdReceta() != null
            ? datos.getIdReceta() : existente.getIdReceta();

        if (!nuevoIdUsuario.equals(existente.getIdUsuario())
                || !nuevoIdReceta.equals(existente.getIdReceta())) {

            UUID idColección = existente.getColección() == null
                ? null : existente.getColección().getId();

            favoritoValidacion.validarNoRepetido(
                nuevoIdUsuario, nuevoIdReceta, idColección
            );

            existente.setIdUsuario(nuevoIdUsuario);
            existente.setIdReceta(nuevoIdReceta);
        }

        existente.setNota(datos.getNota());

        return favoritoRepositorio.save(existente);
    }

    public boolean eliminar(UUID id) {

        Favorito existente = buscarPorId(id);

        favoritoRepositorio.delete(existente);

        return true;
    }

    public List<Favorito> buscarPorIdUsuario(UUID idUsuario) {
        return favoritoRepositorio.findByIdUsuario(idUsuario);
    }

    public List<Favorito> buscarPorColecciónId(UUID idColección) {
        return favoritoRepositorio.findByColecciónId(idColección);
    }

    public Optional<Favorito> buscarPorIdUsuarioAndIdReceta(
            UUID idUsuario, UUID idReceta) {

        return favoritoRepositorio.findByIdUsuarioAndIdReceta(
            idUsuario, idReceta
        );
    }
}