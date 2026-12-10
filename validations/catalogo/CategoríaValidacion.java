package validations.catalogo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import repositories.catalogo.ICategoríaRepositorio;

@Component
public class CategoríaValidacion {

    @Autowired
    private ICategoríaRepositorio repositorio;

    // 1. FORMATO: nombre obligatorio, entre 3 y 60 caracteres
    public void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' es obligatorio: la categoría debe tener un nombre.");
        }
        int largo = nombre.trim().length();
        if (largo < 3 || largo > 60) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' debe tener entre 3 y 60 caracteres (tiene " + largo + ").");
        }
    }

    // 2. FORMATO: urlIcono opcional; si viene, empieza por http:// o https://
    public void validarUrlIcono(String urlIcono) {
        if (urlIcono == null || urlIcono.trim().isEmpty()) {
            return; // es opcional: si no viene, no hay nada que validar
        }
        String url = urlIcono.trim();
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El campo 'urlIcono' debe empezar por http:// o https://.");
        }
    }

    // 3. NEGOCIO: no puede existir otra categoría con el mismo nombre
    public void validarNombreNoRepetido(String nombre) {
        if (nombre == null) {
            return; // que sea obligatorio ya lo revisa validarNombre
        }
        if (repositorio.existsByNombreIgnoreCase(nombre.trim())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El campo 'nombre' no es válido: ya existe una categoría llamada '" + nombre.trim() + "'.");
        }
    }
}