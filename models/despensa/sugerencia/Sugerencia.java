package com.sazon.despensa.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "sugerencias")
public class Sugerencia {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "fecha_generacion", nullable = false)
    private LocalDateTime fechaGeneración;

    @Column(name = "porcentaje_coincidencia", nullable = false)
    private Double porcentajeCoincidencia;

    @Column(name = "aceptada", nullable = false)
    private Boolean aceptada;

    @Column(name = "id_receta", nullable = false)
    private UUID idReceta;

    @ManyToOne
    @JoinColumn(name = "id_despensa", nullable = false)
    @JsonBackReference(value = "despensa-sugerencia")
    private Despensa despensa;

   
    public Sugerencia() {
    }

    
    public Sugerencia(LocalDateTime fechaGeneración, Double porcentajeCoincidencia, Boolean aceptada, UUID idReceta, Despensa despensa) {
        this.fechaGeneración = fechaGeneración;
        this.porcentajeCoincidencia = porcentajeCoincidencia;
        this.aceptada = aceptada;
        this.idReceta = idReceta;
        this.despensa = despensa;
    }

    
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getFechaGeneración() {
        return fechaGeneración;
    }

    public void setFechaGeneración(LocalDateTime fechaGeneración) {
        this.fechaGeneración = fechaGeneración;
    }

    public Double getPorcentajeCoincidencia() {
        return porcentajeCoincidencia;
    }

    public void setPorcentajeCoincidencia(Double porcentajeCoincidencia) {
        this.porcentajeCoincidencia = porcentajeCoincidencia;
    }

    public Boolean getAceptada() {
        return aceptada;
    }

    public void setAceptada(Boolean aceptada) {
        this.aceptada = aceptada;
    }

    public UUID getIdReceta() {
        return idReceta;
    }

    public void setIdReceta(UUID idReceta) {
        this.idReceta = idReceta;
    }

    public Despensa getDespensa() {
        return despensa;
    }

    public void setDespensa(Despensa despensa) {
        this.despensa = despensa;
    }
}