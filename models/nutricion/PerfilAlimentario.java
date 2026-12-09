package com.sazon.nutricion.models;

import java.util.List;
import java.util.UUID;

import com.sazon.nutricion.models.helpers.TipoDieta;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "perfiles_alimentarios")
public class PerfilAlimentario {

    // Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_dieta", nullable = false)
    private TipoDieta tipoDieta;

    @Column(name = "calorias_diarias", nullable = false)
    private Integer caloriasDiarias;

    @Column(name = "peso_kg", nullable = false)
    private Double pesoKg;

    @Column(name = "estatura_cm", nullable = false)
    private Double estaturaCm;

    // Usuario: pertenece a otro módulo, solo se guarda el id
    @Column(name = "id_usuario", nullable = false)
    private UUID idUsuario;

    // Relaciones 1 a muchos
    @OneToMany(mappedBy = "perfilAlimentario")
    @JsonManagedReference(value = "perfilalimentario-restriccionperfil")
    private List<RestriccionPerfil> restricciones;

    @OneToMany(mappedBy = "perfilAlimentario")
    @JsonManagedReference(value = "perfilalimentario-objetivonutricional")
    private List<ObjetivoNutricional> objetivos;

    // Constructores
    public PerfilAlimentario() {
    }

    public PerfilAlimentario(UUID id, TipoDieta tipoDieta, Integer caloriasDiarias, Double pesoKg, Double estaturaCm,
            UUID idUsuario) {
        this.id = id;
        this.tipoDieta = tipoDieta;
        this.caloriasDiarias = caloriasDiarias;
        this.pesoKg = pesoKg;
        this.estaturaCm = estaturaCm;
        this.idUsuario = idUsuario;
    }

    // Getters y setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public TipoDieta getTipoDieta() {
        return tipoDieta;
    }

    public void setTipoDieta(TipoDieta tipoDieta) {
        this.tipoDieta = tipoDieta;
    }

    public Integer getCaloriasDiarias() {
        return caloriasDiarias;
    }

    public void setCaloriasDiarias(Integer caloriasDiarias) {
        this.caloriasDiarias = caloriasDiarias;
    }

    public Double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(Double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public Double getEstaturaCm() {
        return estaturaCm;
    }

    public void setEstaturaCm(Double estaturaCm) {
        this.estaturaCm = estaturaCm;
    }

    public UUID getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(UUID idUsuario) {
        this.idUsuario = idUsuario;
    }

    public List<RestriccionPerfil> getRestricciones() {
        return restricciones;
    }

    public void setRestricciones(List<RestriccionPerfil> restricciones) {
        this.restricciones = restricciones;
    }

    public List<ObjetivoNutricional> getObjetivos() {
        return objetivos;
    }

    public void setObjetivos(List<ObjetivoNutricional> objetivos) {
        this.objetivos = objetivos;
    }
}
