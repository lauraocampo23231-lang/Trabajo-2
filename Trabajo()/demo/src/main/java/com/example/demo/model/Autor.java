package com.example.demo.model;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Autor {
    private String nombre;
    private String nacionalidad;
    private TipoAutor tipo;
    private Deque<Libro> libros;

    // Constructores
    public Autor() {
        this.libros = new ArrayDeque<>();
    }

    public Autor(String nombre, String nacionalidad, TipoAutor tipo) {
        this();
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.tipo = tipo;
    }

    // Métodos set
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public void setTipo(TipoAutor tipo) {
        this.tipo = tipo;
    }

    public void setLibros(Deque<Libro> libros) {
        this.libros = libros;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public TipoAutor getTipo() {
        return tipo;
    }

    public Deque<Libro> getLibros() {
        return libros;
    }

    @Override
    public String toString() {
        return "Autor: " + nombre + " (" + nacionalidad + ") | Tipo: " + tipo;
    }
}

