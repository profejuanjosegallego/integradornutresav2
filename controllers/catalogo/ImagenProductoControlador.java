package com.sazon.controllers.catalogo;
import com.sazon.models.catalogo.ImagenProducto;
import com.sazon.services.catalogo.ImagenProductoServicio;
import java.util.List;
import java.util.Optional;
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

@RestController
@RequestMapping("/api/imagenes-producto")
public class ImagenProductoControlador {

    @Autowired
    private ImagenProductoServicio imagenProductoServicio;

    @PostMapping
    public ResponseEntity<ImagenProducto> guardar(
            @RequestParam UUID idProducto,
            @RequestBody ImagenProducto datos) {
        ImagenProducto imagenGuardada = this.imagenProductoServicio.guardar(idProducto, datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(imagenGuardada);
    }

    @GetMapping
    public ResponseEntity<List<ImagenProducto>> buscarTodos() {
        return ResponseEntity.status(HttpStatus.OK).body(this.imagenProductoServicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ImagenProducto> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(this.imagenProductoServicio.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ImagenProducto> modificar(
            @PathVariable UUID id,
            @RequestBody ImagenProducto datos) {
        return ResponseEntity.status(HttpStatus.OK).body(this.imagenProductoServicio.modificar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        this.imagenProductoServicio.eliminar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/buscar/producto")
    public ResponseEntity<List<ImagenProducto>> buscarPorProducto(@RequestParam UUID idProducto) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.imagenProductoServicio.buscarPorProductoIdOrderByOrdenAsc(idProducto));
    }

    @GetMapping("/buscar/producto-y-es-principal")
    public ResponseEntity<Optional<ImagenProducto>> buscarPorProductoYEsPrincipal(@RequestParam UUID idProducto) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.imagenProductoServicio.buscarPorProductoIdAndEsPrincipalTrue(idProducto));
    }

    @GetMapping("/buscar/texto-alternativo")
    public ResponseEntity<List<ImagenProducto>> buscarPorTextoAlternativo(@RequestParam String texto) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.imagenProductoServicio.buscarPorTextoAlternativoContainingIgnoreCase(texto));
    }
}