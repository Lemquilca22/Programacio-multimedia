package com.example.guia_ciudad_app;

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

            // Botón Llamar (button2) usando el teléfono del lugar seleccionado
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
        }
    }
}