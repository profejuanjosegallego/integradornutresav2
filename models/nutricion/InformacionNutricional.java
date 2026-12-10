package com.example.NutreAppBack2.models.nutricion;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "informacion_nutricional")
public class InformacionNutricional {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "calorias", nullable = false)
    private Double calorías;

    @Column(name = "proteinas_g", nullable = false)
    private Double proteínasG;

    @Column(name = "carbohidratos_g", nullable = false)
    private Double carbohidratosG;

    @Column(name = "grasas_g", nullable = false)
    private Double grasasG;

    @Column(name = "sodio_mg", nullable = false)
    private Double sodioMg;

    @Column(name = "id_producto", nullable = false)
    private UUID idProducto;

    @ManyToOne
    @JoinColumn(name = "id_alergeno", nullable = true)
    @JsonBackReference(value = "alergeno-informacionnutricional")
    private Alergeno alergeno;

    public InformacionNutricional() {
    }

    public InformacionNutricional(Double calorías, Double proteínasG, Double carbohidratosG,
                                  Double grasasG, Double sodioMg, UUID idProducto) {
        this.calorías = calorías;
        this.proteínasG = proteínasG;
        this.carbohidratosG = carbohidratosG;
        this.grasasG = grasasG;
        this.sodioMg = sodioMg;
        this.idProducto = idProducto;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Double getCalorías() {
        return calorías;
    }

    public void setCalorías(Double calorías) {
        this.calorías = calorías;
    }

    public Double getProteínasG() {
        return proteínasG;
    }

    public void setProteínasG(Double proteínasG) {
        this.proteínasG = proteínasG;
    }

    public Double getCarbohidratosG() {
        return carbohidratosG;
    }

    public void setCarbohidratosG(Double carbohidratosG) {
        this.carbohidratosG = carbohidratosG;
    }

    public Double getGrasasG() {
        return grasasG;
    }

    public void setGrasasG(Double grasasG) {
        this.grasasG = grasasG;
    }

    public Double getSodioMg() {
        return sodioMg;
    }

    public void setSodioMg(Double sodioMg) {
        this.sodioMg = sodioMg;
    }

    public UUID getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(UUID idProducto) {
        this.idProducto = idProducto;
    }

    public Alergeno getAlergeno() {
        return alergeno;
    }

    public void setAlergeno(Alergeno alergeno) {
        this.alergeno = alergeno;
    }
}