package com.example.demo.model;

import java.util.Stack;
import java.util.function.Function;

public class Libro {
    private String titulo;
    private Genero genero;
    private TipoAutor tipoAutor;
    private Stack<Integer> paginas;

    // Constructores
    public Libro() {
        this.paginas = new Stack<>();
    }

    public Libro(String titulo, Genero genero, TipoAutor tipoAutor) {
        this();
        this.titulo = titulo;
        this.genero = genero;
        this.tipoAutor = tipoAutor;
    }

    // Métodos set
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public void setTipoAutor(TipoAutor tipoAutor) {
        this.tipoAutor = tipoAutor;
    }

    // Método para agregar páginas
    public void agregarPaginas(int... paginasCapitulos) {
        for (int paginas : paginasCapitulos) {
            this.paginas.push(paginas);
        }
    }

    // Método verTotalPaginas (PUNTO 5)
    public void verTotalPaginas(Function<Libro, Integer> funcion) {
        int total = funcion.apply(this);
        System.out.println("Total de páginas de '" + titulo + "': " + total);
    }

    // Getters
    public String getTitulo() {
        return titulo;
    }

    public Genero getGenero() {
        return genero;
    }

    public TipoAutor getTipoAutor() {
        return tipoAutor;
    }

    public Stack<Integer> getPaginas() {
        return paginas;
    }

    @Override
    public String toString() {
        return "Libro: " + titulo + " | Género: " + genero + " | Tipo Autor: " + tipoAutor;
    }
}

