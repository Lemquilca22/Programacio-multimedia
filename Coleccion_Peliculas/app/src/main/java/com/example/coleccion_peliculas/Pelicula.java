package com.example.coleccion_peliculas;

import java.io.Serializable;

public class Pelicula implements Serializable {

    private String titulo;
    private int anio;
    private int duracion;
    private String genero;
    private double puntuacion;
    private String sinopsis;
    private int poster;       // Imagen interna: R.drawable.xxx
    private String posterUri;

    public Pelicula(String titulo, int anio, int duracion, String genero,
                    double puntuacion, String sinopsis, int poster) {
        this.titulo = titulo;
        this.anio = anio;
        this.duracion = duracion;
        this.genero = genero;
        this.puntuacion = puntuacion;
        this.sinopsis = sinopsis;
        this.poster = poster;
        this.posterUri = null;
    }

    public Pelicula(String titulo, int anio, int duracion, String genero,
                    double puntuacion, String sinopsis, String posterUri) {
        this.titulo = titulo;
        this.anio = anio;
        this.duracion = duracion;
        this.genero = genero;
        this.puntuacion = puntuacion;
        this.sinopsis = sinopsis;
        this.posterUri = posterUri;
        this.poster = R.drawable.ic_launcher_foreground; // respaldo
    }


    public String getTitulo() { return titulo; }
    public int getAnio() { return anio; }
    public int getDuracion() { return duracion; }
    public String getGenero() { return genero; }
    public double getPuntuacion() { return puntuacion; }
    public String getSinopsis() { return sinopsis; }
    public int getPoster() { return poster; }
    public String getPosterUri() { return posterUri; }
}