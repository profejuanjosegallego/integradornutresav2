package controllers.recetario;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sazon.recetario.model.PasoReceta;
import com.sazon.recetario.services.PasoRecetaServicio;

@RestController
@RequestMapping("/api/pasos-receta")
public class PasoRecetaControlador {

    @Autowired
    private PasoRecetaServicio servicio;

    @PostMapping
    public ResponseEntity<PasoReceta> guardar(@RequestParam UUID idReceta, @RequestBody PasoReceta datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.servicio.guardar(idReceta, datos));
    }

    @GetMapping
    public ResponseEntity<List<PasoReceta>> buscarTodos() {
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PasoReceta> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PasoReceta> modificar(@PathVariable UUID id, @RequestBody PasoReceta datos) {
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        this.servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar/receta")
    public ResponseEntity<List<PasoReceta>> buscarPorReceta(@RequestParam UUID idReceta) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.servicio.buscarPorRecetaIdOrderByNumeroPasoAsc(idReceta));
    }

    @GetMapping("/buscar/instruccion")
    public ResponseEntity<List<PasoReceta>> buscarPorInstruccion(@RequestParam String texto) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.servicio.buscarPorInstruccionContainingIgnoreCase(texto));
    }

    @GetMapping("/buscar/duracion-min")
    public ResponseEntity<List<PasoReceta>> buscarPorDuracionMin(@RequestParam Integer minutos) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.servicio.buscarPorDuracionMinGreaterThan(minutos));
    }
}