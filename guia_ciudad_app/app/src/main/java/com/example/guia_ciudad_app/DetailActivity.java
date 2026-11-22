package com.example.guia_ciudad_app;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activityDetail), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialToolbar toolbarDetail = findViewById(R.id.toolbarDetail);
        toolbarDetail.setNavigationOnClickListener(v -> finish());

        Place place = (Place) getIntent().getSerializableExtra("extra_place");

        if (place != null) {
            TextView titleTextView = findViewById(R.id.detailTitle);
            TextView descriptionTextView = findViewById(R.id.detailDescription);
            ImageView imageView = findViewById(R.id.detailImageView);

            TextView addressTextView = findViewById(R.id.textView5);
            TextView phoneTextView = findViewById(R.id.textView6);
            TextView emailTextView = findViewById(R.id.textView7);
            TextView websiteTextView = findViewById(R.id.textView8);

            titleTextView.setText(place.getName());
            descriptionTextView.setText(place.getDescription());
            imageView.setImageResource(place.getImageResource());

            addressTextView.setText("Dirección: " + place.getAddress());
            phoneTextView.setText("Teléfono: " + place.getPhone());
            emailTextView.setText("Correo: " + place.getEmail());
            websiteTextView.setText("Página web: " + place.getWeb());

            // Botón Cómo llegar (button) -> abre mapas con la dirección
            Button mapButton = findViewById(R.id.button);
            mapButton.setOnClickListener(v -> {
                String address = place.getAddress();
                if (address != null && !address.trim().isEmpty()) {
                    Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(address.trim()));
                    Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                    try {
                        startActivity(mapIntent);
                    } catch (ActivityNotFoundException e) {
                        Toast.makeText(this, "No hay aplicación de mapas disponible", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(this, "Dirección no disponible", Toast.LENGTH_SHORT).show();
                }
            });

            // Botón Llamar (button2) -> abre marcador con el teléfono
            Button callButton = findViewById(R.id.button2);
            callButton.setOnClickListener(v -> {
                String phone = place.getPhone();
                if (phone != null && !phone.trim().isEmpty()) {
                    Intent callIntent = new Intent(Intent.ACTION_DIAL);
                    callIntent.setData(Uri.parse("tel:" + phone.trim()));
                    startActivity(callIntent);
                } else {
                    Toast.makeText(this, "Teléfono no disponible", Toast.LENGTH_SHORT).show();
                }
            });

            // Botón Web (button3) -> abre el navegador con la web del lugar
            Button webButton = findViewById(R.id.button3);
            webButton.setOnClickListener(v -> {
                String web = place.getWeb();
                if (web != null && !web.trim().isEmpty()) {
                    String url = web.trim();
                    if (!url.startsWith("http://") && !url.startsWith("https://")) {
                        url = "https://" + url;
                    }
                    Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                    try {
                        startActivity(webIntent);
                    } catch (ActivityNotFoundException e) {
                        Toast.makeText(this, "No hay navegador disponible", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(this, "Página web no disponible", Toast.LENGTH_SHORT).show();
                }
            });

            // Botón Compartir (button4) -> comparte nombre, dirección y web
            Button shareButton = findViewById(R.id.button4);
            shareButton.setOnClickListener(v -> {
                StringBuilder shareText = new StringBuilder();
                if (place.getName() != null) {
                    shareText.append(place.getName());
                }
                if (place.getAddress() != null && !place.getAddress().trim().isEmpty()) {
                    shareText.append("\nDirección: ").append(place.getAddress().trim());
                }
                if (place.getWeb() != null && !place.getWeb().trim().isEmpty()) {
                    shareText.append("\nWeb: ").append(place.getWeb().trim());
                }

                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareText.toString());
                startActivity(Intent.createChooser(shareIntent, "Compartir lugar"));
            });
        }
    }
}