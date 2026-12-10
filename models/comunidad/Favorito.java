package com.example.NutreAppBack2.models.comunidad;

package com.sazon.comunidad.models;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "favoritos")
public class Favorito {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "fecha_agregado", nullable = false)
    private LocalDateTime fechaAgregado;

    @Column(name = "nota", nullable = true, length = 150)
    private String nota;

    @Column(name = "id_receta", nullable = false)
    private UUID idReceta;

    @Column(name = "id_usuario", nullable = false)
    private UUID idUsuario;

    @ManyToOne
    @JoinColumn(name = "id_coleccion", nullable = true)
    @JsonBackReference(value = "coleccion-favorito")
    private Colección colección;

        public Favorito() {
    }

    public Favorito(LocalDateTime fechaAgregado, String nota,
                    UUID idReceta, UUID idUsuario) {
        this.fechaAgregado = fechaAgregado;
        this.nota = nota;
        this.idReceta = idReceta;
        this.idUsuario = idUsuario;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getFechaAgregado() {
        return fechaAgregado;
    }

    public void setFechaAgregado(LocalDateTime fechaAgregado) {
        this.fechaAgregado = fechaAgregado;
    }

    public String getNota() {
        return nota;
    }

    public void setNota(String nota) {
        this.nota = nota;
    }

    public UUID getIdReceta() {
        return idReceta;
    }

    public void setIdReceta(UUID idReceta) {
        this.idReceta = idReceta;
    }

    public UUID getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(UUID idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Colección getColección() {
        return colección;
    }

    public void setColección(Colección colección) {
        this.colección = colección;
    }
}
