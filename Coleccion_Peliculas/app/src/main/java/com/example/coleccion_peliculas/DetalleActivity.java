package com.example.coleccion_peliculas;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide; // NUEVO

import java.util.Locale;

public class DetalleActivity extends AppCompatActivity {
    public static final String EXTRA_PELICULA = "extra_pelicula";
    //Sirve para asignar un nombre para la creación dentro del PeliculaAdapter
    //Y luego poder identificarlo dentro de DetailActivity
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);
        //Establece el layout(diseño visual) de la activity

        ImageView ivPoster = findViewById(R.id.ivDetallePoster);
        TextView tvTitulo = findViewById(R.id.tvDetalleTitulo);
        TextView tvAnio = findViewById(R.id.tvDetalleAnio);
        TextView tvDuracion = findViewById(R.id.tvDetalleDuracion);
        TextView tvGenero = findViewById(R.id.tvDetalleGenero);
        TextView tvPuntuacion = findViewById(R.id.tvDetallePuntuacion);
        TextView tvSinopsis = findViewById(R.id.tvDetalleSinopsis);

        Pelicula pelicula = (Pelicula) getIntent().getSerializableExtra(EXTRA_PELICULA);
        //Recupera la pelicula del intent - La pelicula que se ha seleccionado "ejemplo: Batman o spiderman"

        if (pelicula != null) {
            // NUEVO: imagen de galería con Glide o drawable de siempre
            if (pelicula.getPosterUri() != null) {
                Glide.with(this).load(pelicula.getPosterUri()).into(ivPoster);
            } else {
                ivPoster.setImageResource(pelicula.getPoster());
            }

            tvTitulo.setText(pelicula.getTitulo());
            tvAnio.setText("Año: " + pelicula.getAnio());
            tvDuracion.setText("Duración: " + pelicula.getDuracion() + " min");
            tvGenero.setText("Género: " + pelicula.getGenero());
            tvPuntuacion.setText(String.format(Locale.getDefault(), "%.1f / 10", pelicula.getPuntuacion()));
            tvSinopsis.setText(pelicula.getSinopsis());
        }
    }
}