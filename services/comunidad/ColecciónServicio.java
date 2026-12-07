package com.sazon.comunidad.services;

import com.sazon.comunidad.models.Colección;
import com.sazon.comunidad.repositories.IColecciónRepositorio;
import com.sazon.comunidad.validations.ColecciónValidacion;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ColecciónServicio {

    @Autowired
    private IColecciónRepositorio colecciónRepositorio;

    @Autowired
    private ColecciónValidacion colecciónValidacion;

    public Colección guardar(Colección datos) {
        colecciónValidacion.validarNombre(datos.getNombre());
        colecciónValidacion.validarDescripción(datos.getDescripción());
        colecciónValidacion.validarNombreNoRepetido(datos.getIdUsuario(), datos.getNombre());
        return colecciónRepositorio.save(datos);
    }

    public Colección buscarPorId(UUID id) {
        return colecciónRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Colección no encontrada."));
    }

    public List<Colección> buscarTodos() {
        return colecciónRepositorio.findAll();
    }

    public Colección modificar(UUID id, Colección datos) {
        Colección existente = buscarPorId(id);
        String nombre = datos.getNombre() == null
                ? existente.getNombre()
                : datos.getNombre();
        String descripción = datos.getDescripción();

        colecciónValidacion.validarNombre(nombre);
        colecciónValidacion.validarDescripción(descripción);
        if (!existente.getNombre().equalsIgnoreCase(nombre)) {
            colecciónValidacion.validarNombreNoRepetido(existente.getIdUsuario(), nombre);
        }

        existente.setNombre(nombre);
        existente.setDescripción(descripción);
        if (datos.getPública() != null) {
            existente.setPública(datos.getPública());
        }
        return colecciónRepositorio.save(existente);
    }

    public boolean eliminar(UUID id) {
        Colección existente = buscarPorId(id);
        colecciónRepositorio.delete(existente);
        return true;
    }

    public List<Colección> buscarPorIdUsuario(UUID idUsuario) {
        return colecciónRepositorio.findByIdUsuario(idUsuario);
    }

    public List<Colección> buscarPorPúblicaTrue() {
        return colecciónRepositorio.findByPúblicaTrue();
    }

    public List<Colección> buscarPorNombreContainingIgnoreCase(String nombre) {
        return colecciónRepositorio.findByNombreContainingIgnoreCase(nombre);
    }
}
