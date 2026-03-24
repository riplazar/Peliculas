package com.example.demo;

public class Pelicula {

    private Long id;
    private String titulo;
    private int anio;
    private String director;
    private String genero;
    private String sinopsis;

       public Pelicula(Long id, String titulo, int anio, String director, String genero, String sinopsis) {
        this.id = id;
        this.titulo = titulo;
        this.anio = anio;
        this.director = director;
        this.genero = genero;
        this.sinopsis = sinopsis;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public int getAnio() { return anio; }
    public String getDirector() { return director; }
    public String getGenero() { return genero; }
    public String getSinopsis() { return sinopsis; }


}
