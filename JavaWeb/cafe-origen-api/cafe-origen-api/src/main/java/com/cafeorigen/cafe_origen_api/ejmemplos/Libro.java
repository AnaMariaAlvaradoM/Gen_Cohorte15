package com.cafeorigen.cafe_origen_api.ejmemplos;

import jakarta.persistence.*;

@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(
            name = "titulo_libro",   // nombre de la columna
            nullable = false,        // NOT NULL
            unique = true,           // UNIQUE
            length = 150)
    private String titulo;
    private int anio;

    public Libro() {
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
}