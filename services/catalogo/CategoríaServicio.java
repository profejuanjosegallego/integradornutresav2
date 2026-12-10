package services.catalogo;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import models.catalogo.Categoría;
import repositories.catalogo.ICategoríaRepositorio;
import validations.catalogo.CategoríaValidacion;

@Service
public class CategoríaServicio {

    @Autowired
    private ICategoríaRepositorio repositorio;

    @Autowired
    private CategoríaValidacion validacion;

    // ---------- CRUD ----------

    // Guardar: valida (las 3 validaciones) ANTES de guardar
    public Categoría guardar(Categoría datos) {
        validacion.validarNombre(datos.getNombre());
        validacion.validarUrlIcono(datos.getUrlIcono());
        validacion.validarNombreNoRepetido(datos.getNombre());

        if (datos.getActiva() == null) {
            datos.setActiva(true); // si no la mandan, la categoría queda activa
        }
        return repositorio.save(datos);
    }

    // Buscar por id: lo devuelve o lanza 404 si no existe
    public Categoría buscarPorId(UUID id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No existe una categoría con el id " + id + "."));
    }

    // Buscar todos
    public List<Categoría> buscarTodos() {
        return repositorio.findAll();
    }

    // Modificar: los 3 pasos de clase
    public Categoría modificar(UUID id, Categoría datos) {
        // 1. Precarga lo que hay en la BD (404 si no existe)
        Categoría categoríaActual = buscarPorId(id);

        // 2. Valida y cambia SOLO lo permitido (nunca el id ni el usuario creador)
        validacion.validarNombre(datos.getNombre());
        validacion.validarUrlIcono(datos.getUrlIcono());
        if (!categoríaActual.getNombre().equalsIgnoreCase(datos.getNombre().trim())) {
            validacion.validarNombreNoRepetido(datos.getNombre()); // solo si cambió el nombre
        }

        categoríaActual.setNombre(datos.getNombre());
        categoríaActual.setDescripción(datos.getDescripción());
        categoríaActual.setUrlIcono(datos.getUrlIcono());
        if (datos.getActiva() != null) {
            categoríaActual.setActiva(datos.getActiva());
        }

        // 3. Vuelve a guardar
        return repositorio.save(categoríaActual);
    }

    // Eliminar: 404 si no existe; si existe, lo borra
    public boolean eliminar(UUID id) {
        if (!repositorio.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "No existe una categoría con el id " + id + ".");
        }
        repositorio.deleteById(id);
        return true;
    }

    // ---------- Las 3 consultas del repositorio ----------

    public List<Categoría> buscarPorNombreContainingIgnoreCase(String nombre) {
        return repositorio.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Categoría> buscarPorActivaTrue() {
        return repositorio.findByActivaTrue();
    }

    public List<Categoría> buscarPorIdUsuarioCreador(UUID idUsuarioCreador) {
        return repositorio.findByIdUsuarioCreador(idUsuarioCreador);
    }
}


