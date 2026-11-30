package com.sazon.planificador.models;

import com.sazon.planificador.models.helpers.DíaSemana;
import com.sazon.planificador.models.helpers.TipoComida;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "comidas_planificadas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ComidaPlanificada {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "dia_semana", nullable = false)
    private DíaSemana díaSemana;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_comida", nullable = false)
    private TipoComida tipoComida;

    @Column(name = "porciones", nullable = false)
    private Integer porciones;

    // Apunta a otro grupo: se guarda solo el id, no es relación
    @Column(name = "id_receta", nullable = false)
    private UUID idReceta;
}