package com.sazon.nutricion.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.sazon.nutricion.models.helpers.TipoRestriccion;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "restricciones_perfil")
public class RestriccionPerfil {

    // Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private TipoRestriccion tipo;

    @Column(name = "observacion", nullable = true, length = 255)
    private String observacion;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro;

    @ManyToOne
    @JoinColumn(name = "id_perfil_alimentario", nullable = false)
    @JsonBackReference(value = "perfilalimentario-restriccionperfil")
    private PerfilAlimentario perfilAlimentario;

    @ManyToOne
    @JoinColumn(name = "id_alergeno", nullable = false)
    @JsonBackReference(value = "alergeno-restriccionperfil")
    private Alergeno alergeno;

    // Constructores
    public RestriccionPerfil() {
    }

    public RestriccionPerfil(TipoRestriccion tipo, String observacion, LocalDate fechaRegistro) {
        this.tipo = tipo;
        this.observacion = observacion;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters y setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public TipoRestriccion getTipo() { return tipo; }
    public void setTipo(TipoRestriccion tipo) { this.tipo = tipo; }
    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public PerfilAlimentario getPerfilAlimentario() { return perfilAlimentario; }
    public void setPerfilAlimentario(PerfilAlimentario perfilAlimentario) { this.perfilAlimentario = perfilAlimentario; }
    public Alergeno getAlergeno() { return alergeno; }
    public void setAlergeno(Alergeno alergeno) { this.alergeno = alergeno; }
}
