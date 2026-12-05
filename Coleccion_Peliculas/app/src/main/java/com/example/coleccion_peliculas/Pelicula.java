package com.example.coleccion_peliculas;

public class Pelicula {

    // ===== ATRIBUTOS =====
    private String titulo;
    private int anio;
    private int duracion;
    private String genero;
    private double puntuacion;
    private String sinopsis;
    private int poster; //Para referencia a la imagen: R.drawable.xxx

    // ===== CONSTRUCTOR =====
    public Pelicula(String titulo, int anio, int duracion, String genero,
                    double puntuacion, String sinopsis, int poster) {
        this.titulo = titulo;
        this.anio = anio;
        this.duracion = duracion;
        this.genero = genero;
        this.puntuacion = puntuacion;
        this.sinopsis = sinopsis;
        this.poster = poster;
    }

    // ===== GETTERS =====
    public String getTitulo() { return titulo; }
    public int getAnio() { return anio; }
    public int getDuracion() { return duracion; }
    public String getGenero() { return genero; }
    public double getPuntuacion() { return puntuacion; }
    public String getSinopsis() { return sinopsis; }
    public int getPoster() { return poster; }
}
