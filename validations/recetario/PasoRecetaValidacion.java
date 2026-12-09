package validations.recetario;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.recetario.repositories.IPasoRecetaRepositorio;
import com.sazon.recetario.repositories.IRecetaRepositorio;

@Component
public class PasoRecetaValidacion {

    @Autowired
    private IPasoRecetaRepositorio repositorio;

    @Autowired
    private IRecetaRepositorio repositorioReceta;


    public void validarNumeroPaso(Integer numeroPaso) {
        if (numeroPaso == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El número de paso es obligatorio");
        }
        if (numeroPaso < 1 || numeroPaso > 50) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El número de paso debe estar entre 1 y 50");
        }
    }

    // Formato 2: obligatoria, entre 10 y 500 caracteres
    public void validarInstruccion(String instruccion) {
        if (instruccion == null || instruccion.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La instrucción es obligatoria");
        }
        int largo = instruccion.trim().length();
        if (largo < 10 || largo > 500) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La instrucción debe tener entre 10 y 500 caracteres");
        }
    }

    public void validarPasoNoRepetido(UUID idReceta, Integer numeroPaso) {
        if (idReceta == null || !this.repositorioReceta.existsById(idReceta)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La receta indicada no existe");
        }
        if (this.repositorio.existsByRecetaIdAndNumeroPaso(idReceta, numeroPaso)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La receta ya tiene un paso con el número " + numeroPaso);
        }
    }
}
