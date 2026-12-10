package models.catalogo;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "categorias")
public class Categoría {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "nombre", nullable = false, length = 60)
    private String nombre;

    @Column(name = "descripcion", nullable = true, length = 255)
    private String descripción;

    @Column(name = "url_icono", nullable = true, length = 255)
    private String urlIcono;

    @Column(name = "activa", nullable = false)
    private Boolean activa;

    // Apunta a usuarios (otro módulo): NO es relación, solo la columna con el id
    @Column(name = "id_usuario_creador", nullable = false)
    private UUID idUsuarioCreador;

    // Relación 1 Categoría -> muchos Producto (compañero: Santiago Ocampo Vargas, G1-PRO)
    @OneToMany(mappedBy = "categoría")
    @JsonManagedReference(value = "categoria-producto")
    private List<Producto> productos = new ArrayList<>();

    // Constructor vacío
    public Categoría() {
    }

    // Constructor con los atributos simples
    public Categoría(String nombre, String descripción, String urlIcono,
                     Boolean activa, UUID idUsuarioCreador) {
        this.nombre = nombre;
        this.descripción = descripción;
        this.urlIcono = urlIcono;
        this.activa = activa;
        this.idUsuarioCreador = idUsuarioCreador;
    }

    // Getters y setters de TODO
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripción() {
        return descripción;
    }

    public void setDescripción(String descripción) {
        this.descripción = descripción;
    }

    public String getUrlIcono() {
        return urlIcono;
    }

    public void setUrlIcono(String urlIcono) {
        this.urlIcono = urlIcono;
    }

    public Boolean getActiva() {
        return activa;
    }

    public void setActiva(Boolean activa) {
        this.activa = activa;
    }

    public UUID getIdUsuarioCreador() {
        return idUsuarioCreador;
    }

    public void setIdUsuarioCreador(UUID idUsuarioCreador) {
        this.idUsuarioCreador = idUsuarioCreador;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
}