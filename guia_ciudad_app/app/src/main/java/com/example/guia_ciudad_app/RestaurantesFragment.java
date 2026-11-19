package com.example.guia_ciudad_app;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

public class RestaurantesFragment extends Fragment {

    private RecyclerView recyclerView;
    private PlaceAdapter placeAdapter;
    private List<Place> restaurantList;

    public RestaurantesFragment() {
        // Constructor vacío requerido por Android
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_restaurantes, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewRestaurantes);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        restaurantList = new ArrayList<>();

        restaurantList.add(new Place(
                "Can Culleretes",
                "Restaurante histórico de cocina tradicional catalana en pleno centro de Barcelona.",
                R.drawable.ic_launcher_foreground,
                "Carrer d'en Quintana 5, Barcelona",
                "+34 933 173 022",
                "info@canculleretes.com",
                "https://canculleretes.com"
        ));

        restaurantList.add(new Place(
                "7 Portes",
                "Clásico restaurante con más de un siglo de historia, especializado en arroces y platos tradicionales.",
                R.drawable.ic_launcher_foreground,
                "Passeig d'Isabel II 14, Barcelona",
                "+34 933 193 033",
                "reservas@7portes.com",
                "https://7portes.com"
        ));

        placeAdapter = new PlaceAdapter(restaurantList, place -> {
            Intent intent = new Intent(getContext(), DetailActivity.class);
            intent.putExtra("extra_place", place);
            startActivity(intent);
        });

        recyclerView.setAdapter(placeAdapter);

        return view;
    }
}