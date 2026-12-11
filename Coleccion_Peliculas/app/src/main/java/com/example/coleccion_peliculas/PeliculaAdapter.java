package com.example.coleccion_peliculas;
import java.util.ArrayList;
import java.util.Locale;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

public class PeliculaAdapter extends RecyclerView.Adapter<PeliculaAdapter.PeliculaViewHolder> {
    private final ArrayList<Pelicula> listaPeliculas;
    public PeliculaAdapter(ArrayList<Pelicula> listaPeliculas) {
        this.listaPeliculas = listaPeliculas;
    }
    //Constructor creado para guardar las peliculas que cree en MainActivity
    @NonNull
    @Override
    public PeliculaAdapter.PeliculaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pelicula, parent, false);
        return new PeliculaViewHolder(vista);
        //En esta parte se ha convertido el xml en un objeto view | xml--> view
        //Ese objeto view se pasa al constructor del viewHolder | view--> PeliculaViewHolder(view)
    }

    //Bind = Enlazar
    //El onCreateViewHolder ha creado la ficha en "Blanco"
    //El onBindHolder lo que hace es rellenar esa ficha con los datos de la película
    @Override
    public void onBindViewHolder(@NonNull PeliculaAdapter.PeliculaViewHolder holder, int position) {
        Pelicula pelicula = listaPeliculas.get(position);
        // Toma la pelicula según la posición que está en el ArrayList || Notas para entender
        // Va recorriendo una a una estas listas hasta que están todas las tarjetas llenas

        // si tengo una imagen de galería la carga Glide, si no el drawable de siempre
        // (Modificación después de comentario en clase 11/12)
        if (pelicula.getPosterUri() != null) {
            Glide.with(holder.itemView.getContext())
                    .load(pelicula.getPosterUri())
                    .placeholder(R.drawable.ic_launcher_foreground)
                    .into(holder.ivPoster);
        } else {
            // Limpiar Glide: el RecyclerView reutiliza filas y podría salir la imagen de otra peli
            Glide.with(holder.itemView.getContext()).clear(holder.ivPoster);
            holder.ivPoster.setImageResource(pelicula.getPoster());
        }

        holder.tvTitulo.setText(pelicula.getTitulo());
        holder.tvAnio.setText(String.valueOf(pelicula.getAnio()));
        holder.tvPuntuacion.setText(String.format(Locale.getDefault(), "%.1f / 10", pelicula.getPuntuacion()));

        //Esta parte viene a ser la fila (Todo lo que va dentro del constraintLayout)
        holder.itemView.setOnClickListener(v -> {
            Context context = v.getContext();
            Intent intent = new Intent(context, DetalleActivity.class);
            intent.putExtra(DetalleActivity.EXTRA_PELICULA, pelicula);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaPeliculas.size();
    }
    //Repasar como sirve esto al volver a tocar el código de aqui para abajo.
    public void agregarPelicula(Pelicula pelicula) {
        listaPeliculas.add(pelicula);
        notifyItemInserted(listaPeliculas.size() - 1);
    }
    public static class PeliculaViewHolder extends RecyclerView.ViewHolder {
        //Este constructor da una referencia de como se verá cada pelicula
        //Resumen: Crea un objeto que contiene las 4 vistas en una sola (Fila)
        ImageView ivPoster;
        TextView tvTitulo;
        TextView tvAnio;
        TextView tvPuntuacion;
        public PeliculaViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPoster = itemView.findViewById(R.id.ivPoster);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvAnio = itemView.findViewById(R.id.tvAnio);
            tvPuntuacion = itemView.findViewById(R.id.tvPuntuacion);
        }//Este constructor es usado en el return new PeliculaViewHolder(vista)
    }
}