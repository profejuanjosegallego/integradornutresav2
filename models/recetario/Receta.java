package com.sazon.recetario.models;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "receta")
public class Receta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "titulo", nullable = false, length = 150)
    private String titulo;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "tiempo_preparacion_min", nullable = false)
    private Integer tiempoPreparacionMin;

    @Column(name = "porciones", nullable = false)
    private Integer porciones;

    @Column(name = "id_usuario_autor", nullable = false)
    private UUID idUsuarioAutor;

    // RELACIÓN: Muchos Receta -> 1 CategoriaReceta (G2-CRE)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_categoria_receta", nullable = false)
    private CategoriaReceta categoriaReceta;

    // RELACIÓN: 1 Receta -> Muchos PasoReceta (G2-PAS)
    @OneToMany(mappedBy = "receta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PasoReceta> pasos = new ArrayList<>();

    // RELACIÓN: 1 Receta -> Muchos IngredienteReceta (G2-ING)
    @OneToMany(mappedBy = "receta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<IngredienteReceta> ingredientes = new ArrayList<>();

    // RELACIÓN: 1 Receta -> Muchos FotoReceta (G2-FOT)
    @OneToMany(mappedBy = "receta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FotoReceta> fotos = new ArrayList<>();

    public Receta() {
    }

    public Receta(UUID id, String titulo, String descripcion, Integer tiempoPreparacionMin, Integer porciones,
            UUID idUsuarioAutor, CategoriaReceta categoriaReceta) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.tiempoPreparacionMin = tiempoPreparacionMin;
        this.porciones = porciones;
        this.idUsuarioAutor = idUsuarioAutor;
        this.categoriaReceta = categoriaReceta;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getTiempoPreparacionMin() {
        return tiempoPreparacionMin;
    }

    public void setTiempoPreparacionMin(Integer tiempoPreparacionMin) {
        this.tiempoPreparacionMin = tiempoPreparacionMin;
    }

    public Integer getPorciones() {
        return porciones;
    }

    public void setPorciones(Integer porciones) {
        this.porciones = porciones;
    }

    public UUID getIdUsuarioAutor() {
        return idUsuarioAutor;
    }

    public void setIdUsuarioAutor(UUID idUsuarioAutor) {
        this.idUsuarioAutor = idUsuarioAutor;
    }

    public CategoriaReceta getCategoriaReceta() {
        return categoriaReceta;
    }

    public void setCategoriaReceta(CategoriaReceta categoriaReceta) {
        this.categoriaReceta = categoriaReceta;
    }

    public List<PasoReceta> getPasos() {
        return pasos;
    }

    public void setPasos(List<PasoReceta> pasos) {
        this.pasos = pasos;
    }

    public List<IngredienteReceta> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(List<IngredienteReceta> ingredientes) {
        this.ingredientes = ingredientes;
    }

    public List<FotoReceta> getFotos() {
        return fotos;
    }

    public void setFotos(List<FotoReceta> fotos) {
        this.fotos = fotos;
    }

    @Override
    public String toString() {
        return "Receta [id=" + id + ", titulo=" + titulo + ", descripcion=" + descripcion
                + ", tiempoPreparacionMin=" + tiempoPreparacionMin + ", porciones=" + porciones
                + ", idUsuarioAutor=" + idUsuarioAutor + "]";
    }
}