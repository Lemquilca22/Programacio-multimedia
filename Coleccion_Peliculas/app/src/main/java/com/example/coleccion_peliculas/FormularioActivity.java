package com.example.coleccion_peliculas;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class FormularioActivity extends AppCompatActivity {
    public static final String EXTRA_NUEVA_PELICULA = "extra_nueva_pelicula";

    // Guarda la URI de la imagen elegida (null si no se elige ninguna)
    private String posterUri = null;
    private ImageView ivPreview;

    // Abre el selector de fotos y recibe la URI elegida
    // Es como el formularioLauncher de MainActivity, pero devuelve una Uri en vez de un Intent
    private final ActivityResultLauncher<PickVisualMediaRequest> elegirImagenLauncher =
            registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
                if (uri != null) {
                    posterUri = uri.toString();
                    Glide.with(this).load(uri).into(ivPreview);
                }
                // Si uri == null el usuario ha cancelado, no hacemos nada
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario);

        EditText etTitulo = findViewById(R.id.etTitulo);
        EditText etAnio = findViewById(R.id.etAnio);
        EditText etDuracion = findViewById(R.id.etDuracion);
        EditText etGenero = findViewById(R.id.etGenero);
        EditText etPuntuacion = findViewById(R.id.etPuntuacion);
        EditText etSinopsis = findViewById(R.id.etSinopsis);
        Button btnGuardar = findViewById(R.id.btnGuardar);

        ivPreview = findViewById(R.id.ivPreview);
        Button btnElegirImagen = findViewById(R.id.btnElegirImagen);

        // Al pulsar, abre la galería mostrando solo imágenes
        btnElegirImagen.setOnClickListener(v ->
                elegirImagenLauncher.launch(new PickVisualMediaRequest.Builder()
                        .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                        .build())
        );

        btnGuardar.setOnClickListener(v -> {
            String titulo = etTitulo.getText().toString();
            String anioStr = etAnio.getText().toString();
            String duracionStr = etDuracion.getText().toString();
            String genero = etGenero.getText().toString();
            String puntuacionStr = etPuntuacion.getText().toString();
            String sinopsis = etSinopsis.getText().toString();
            if (TextUtils.isEmpty(titulo) ||
                    TextUtils.isEmpty(anioStr) || TextUtils.isEmpty(duracionStr) ||
                    TextUtils.isEmpty(genero) || TextUtils.isEmpty(puntuacionStr) || TextUtils.isEmpty(sinopsis)) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }
            //Esta if establece la condición para que todos los campos sean válidos

            int anio;
            int duracion;
            double puntuacion;
            //El siguiente try es para cambiar los valores de forma segura,
            //Lanzando un Toast para que así no pete el programa y solo mande un msg
            try {
                anio = Integer.parseInt(anioStr);
                duracion = Integer.parseInt(duracionStr);
                puntuacion = Double.parseDouble(puntuacionStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Revisa que año, duración y puntuación sean válidos", Toast.LENGTH_SHORT).show();
                return;
            }
            if (puntuacion < 0 || puntuacion > 10) {
                Toast.makeText(this, "La puntuación debe estar entre 0 y 10", Toast.LENGTH_SHORT).show();
                return;
            }

            // Si hay imagen elegida usa el constructor con String, si no el de drawable
            Pelicula nuevaPelicula = (posterUri != null)
                    ? new Pelicula(titulo, anio, duracion, genero, puntuacion, sinopsis, posterUri)
                    : new Pelicula(titulo, anio, duracion, genero, puntuacion, sinopsis, R.drawable.ic_launcher_foreground);

            Intent intent = new Intent();
            intent.putExtra(EXTRA_NUEVA_PELICULA, nuevaPelicula);
            setResult(RESULT_OK, intent);
            finish();
        });
    }
}