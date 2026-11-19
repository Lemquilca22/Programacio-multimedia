package com.example.guia_ciudad_app;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

public class MonumentosFragment extends Fragment {

    private RecyclerView recyclerView;
    private PlaceAdapter placeAdapter;
    private List<Place> monumentList;

    public MonumentosFragment() {
        // Constructor vacío requerido por Android
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_monumentos, container, false);


        recyclerView = view.findViewById(R.id.recyclerViewMonumentos);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));


        monumentList = new ArrayList<>();

        // lugares de ejemplo
        monumentList.add(new Place(
                "Sagrada Familia",
                "Expiatorio templo diseñado por Antoni Gaudí, obra maestra del modernismo catalán.",
                R.drawable.ic_launcher_foreground,
                "Calle Mallorca 401, Barcelona",
                "+34 932 080 414",
                "info@sagradafamilia.org",
                "https://sagradafamilia.org"
        ));

        monumentList.add(new Place(
                "Parque Güell",
                "Parque público con jardines y elementos arquitectónicos de Gaudí situado en la solana del Monte Carmelo.",
                R.drawable.ic_launcher_foreground,
                "Calle Olot 7, Barcelona",
                "+34 933 177 658",
                "parkguell@bcn.cat",
                "https://parkguell.barcelona"
        ));

        monumentList.add(new Place(
                "Casa Batlló",
                "Renovación profunda de un edificio de viviendas tradicional realizada por Antoni Gaudí.",
                R.drawable.ic_launcher_foreground,
                "Paseo de Gracia 43, Barcelona",
                "+34 932 160 306",
                "info@casabatllo.es",
                "https://casabatllostore.com"
        ));


        placeAdapter = new PlaceAdapter(monumentList, place -> {
            Intent intent = new Intent(getContext(), DetailActivity.class);// se traduce a viajar de pantalla actual a detailActivity
            intent.putExtra("extra_place", place);//está aquí para llevar el objeto place con todos sus datos
            startActivity(intent);
        });

        // Conectamos el adaptador al RecyclerView
        recyclerView.setAdapter(placeAdapter);

        return view;
    }
}