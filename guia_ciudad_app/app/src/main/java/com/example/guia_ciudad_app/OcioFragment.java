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

public class OcioFragment extends Fragment {

    private RecyclerView recyclerView;
    private PlaceAdapter placeAdapter;
    private List<Place> leisureList;

    public OcioFragment() {
        // Constructor vacío requerido por Android
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_ocio, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewOcio);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        leisureList = new ArrayList<>();

        leisureList.add(new Place(
                "L'Aquàrium de Barcelona",
                "Acuario mediterráneo con grandes tanques y túnel submarino en el Port Vell.",
                R.drawable.ic_launcher_foreground,
                "Moll d'Espanya del Port Vell, Barcelona",
                "+34 932 217 474",
                "info@aquariumbarcelona.com",
                "https://www.aquariumbarcelona.com"
        ));

        leisureList.add(new Place(
                "Telefèric de Montjuïc",
                "Teleférico con vistas panorámicas sobre la ciudad y el puerto hasta el castillo de Montjuïc.",
                R.drawable.ic_launcher_foreground,
                "Avinguda de Miramar 30, Barcelona",
                "+34 932 564 430",
                "informacioturisme@barcelonaturisme.com",
                "https://www.telefericdemontjuic.cat"
        ));

        placeAdapter = new PlaceAdapter(leisureList, place -> {
            Intent intent = new Intent(getContext(), DetailActivity.class);
            intent.putExtra("extra_place", place);
            startActivity(intent);
        });

        recyclerView.setAdapter(placeAdapter);

        return view;
    }
}