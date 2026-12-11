package com.example.coleccion_peliculas;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<Pelicula> listaPeliculas;
    private RecyclerView recyclerPeliculas;
    private PeliculaAdapter adapter;
    private final ActivityResultLauncher<Intent> formularioLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            //La diferencia de este con el que está en PeliculaAdapter es que
            // abre un activity pero espera un resultado
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Pelicula nuevaPelicula = (Pelicula) result.getData()
                            .getSerializableExtra(FormularioActivity.EXTRA_NUEVA_PELICULA);
                    if (nuevaPelicula != null) {
                        listaPeliculas.add(nuevaPelicula);
                        adapter.notifyItemInserted(listaPeliculas.size() - 1);
                        recyclerPeliculas.scrollToPosition(listaPeliculas.size() - 1);
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        cargarPeliculas();
        Log.d("MainActivity", "Películas cargadas: " + listaPeliculas.size());
        recyclerPeliculas = findViewById(R.id.recyclerPeliculas);
        recyclerPeliculas.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PeliculaAdapter(listaPeliculas);
        recyclerPeliculas.setAdapter(adapter);

        FloatingActionButton fabAgregar = findViewById(R.id.fabAgregar);
        fabAgregar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FormularioActivity.class);
            formularioLauncher.launch(intent);//Manda el viaje a traves del recepcionsita
        });
    }
    private void cargarPeliculas() {
        listaPeliculas = new ArrayList<>();

        listaPeliculas.add(new Pelicula("Inception", 2010, 148, "Ciencia ficción", 8.8,
                "Un ladrón que roba secretos infiltrándose en los sueños recibe un último encargo: implantar una idea en la mente de un empresario.",
                R.drawable.poster_inception));

        listaPeliculas.add(new Pelicula("Interstellar", 2014, 169, "Ciencia ficción", 8.7,
                "Con la Tierra al borde del colapso, un grupo de astronautas viaja a través de un agujero de gusano en busca de un nuevo hogar para la humanidad.",
                R.drawable.poster_interstellar));

        listaPeliculas.add(new Pelicula("The Dark Knight", 2008, 152, "Acción", 9.0,
                "Batman se enfrenta al Joker, un criminal caótico que pone a prueba los límites morales del héroe y de toda Gotham.",
                R.drawable.poster_dark_knight));

        listaPeliculas.add(new Pelicula("Avengers: Endgame", 2019, 181, "Acción", 8.4,
                "Tras la derrota frente a Thanos, los Vengadores supervivientes se reúnen para intentar revertir sus actos.",
                R.drawable.poster_endgame));

        listaPeliculas.add(new Pelicula("Spider-Man: No Way Home", 2021, 148, "Acción", 8.2,
                "Con su identidad revelada, Peter Parker pide ayuda al Doctor Strange, pero el hechizo abre la puerta a villanos de otros universos.",
                R.drawable.poster_spiderman));

        listaPeliculas.add(new Pelicula("Dune", 2021, 155, "Ciencia ficción", 8.0,
                "Paul Atreides llega a Arrakis, el planeta desértico más peligroso del universo, donde se libra una guerra por su recurso más valioso.",
                R.drawable.poster_dune));

        listaPeliculas.add(new Pelicula("Pulp Fiction", 1994, 154, "Crimen", 8.9,
                "Las historias de dos sicarios, un boxeador y una pareja de atracadores se entrelazan en Los Ángeles.",
                R.drawable.poster_pulp_fiction));

        listaPeliculas.add(new Pelicula("Fight Club", 1999, 139, "Drama", 8.8,
                "Un oficinista insomne y un carismático vendedor de jabón fundan un club de lucha clandestino que se les va de las manos.",
                R.drawable.poster_fight_club));

        listaPeliculas.add(new Pelicula("Forrest Gump", 1994, 142, "Drama", 8.8,
                "Un hombre sencillo y de buen corazón vive sin proponérselo algunos de los momentos más importantes de la historia de EE. UU.",
                R.drawable.poster_forrest_gump));

        listaPeliculas.add(new Pelicula("The Matrix", 1999, 136, "Ciencia ficción", 8.7,
                "Un hacker descubre que el mundo en el que vive es una simulación creada por máquinas y se une a la rebelión.",
                R.drawable.poster_matrix));
    }
}