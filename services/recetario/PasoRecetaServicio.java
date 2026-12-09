package services.recetario;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.sazon.recetario.model.PasoReceta;
import com.sazon.recetario.model.Receta;
import com.sazon.recetario.repositories.IPasoRecetaRepositorio;
import com.sazon.recetario.repositories.IRecetaRepositorio;
import com.sazon.recetario.validations.PasoRecetaValidacion;

@Service
public class PasoRecetaServicio {

    @Autowired
    private IPasoRecetaRepositorio repositorio;

    @Autowired
    private PasoRecetaValidacion validador;

    @Autowired
    private IRecetaRepositorio repositorioReceta;

    public PasoReceta guardar(UUID idReceta, PasoReceta datos) {
        
        validador.validarNumeroPaso(datos.getNumeroPaso());
        validador.validarInstruccion(datos.getInstruccion());
        validador.validarPasoNoRepetido(idReceta, datos.getNumeroPaso());

        // 2) Cargar el padre y colgarlo (@JsonBackReference: no llega en el JSON)
        Receta receta = this.repositorioReceta.findById(idReceta).get();
        datos.setReceta(receta);

        
        return this.repositorio.save(datos);
    }

    public PasoReceta buscarPorId(UUID id) {
        Optional<PasoReceta> encontrado = this.repositorio.findById(id);
        if (!encontrado.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Paso de receta no encontrado");
        }
        return encontrado.get();
    }

    public List<PasoReceta> buscarTodos() {
        return this.repositorio.findAll();
    }

    public PasoReceta modificar(UUID id, PasoReceta datos) {
        PasoReceta existente = this.buscarPorId(id);

        
        validador.validarNumeroPaso(datos.getNumeroPaso());
        validador.validarInstruccion(datos.getInstruccion());
        if (!existente.getNumeroPaso().equals(datos.getNumeroPaso())) {
            
            validador.validarPasoNoRepetido(existente.getReceta().getId(), datos.getNumeroPaso());
        }
        existente.setNumeroPaso(datos.getNumeroPaso());
        existente.setInstruccion(datos.getInstruccion());
        existente.setDuracionMin(datos.getDuracionMin());

        
        return this.repositorio.save(existente);
    }

    public boolean eliminar(UUID id) {
        this.buscarPorId(id);
        this.repositorio.deleteById(id);
        return true;
    }

    public List<PasoReceta> buscarPorRecetaIdOrderByNumeroPasoAsc(UUID idReceta) {
        return this.repositorio.findByRecetaIdOrderByNumeroPasoAsc(idReceta);
    }

    public List<PasoReceta> buscarPorInstruccionContainingIgnoreCase(String texto) {
        return this.repositorio.findByInstruccionContainingIgnoreCase(texto);
    }

    public List<PasoReceta> buscarPorDuracionMinGreaterThan(Integer minutos) {
        return this.repositorio.findByDuracionMinGreaterThan(minutos);
    }
}
