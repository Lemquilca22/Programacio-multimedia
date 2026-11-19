package com.example.guia_ciudad_app;

import java.io.Serializable;

public class Place implements Serializable {
    private String name;
    private String description;
    private int imageResource; // Para guardar la imagen asociada
    private String address;
    private String phone;
    private String email;
    private String web;
    private String category; // Ej: "Monumentos", "Restaurantes", "Ocio"

    // Constructor original (por si creas lugares sin especificar categoría)
    public Place(String name, String description, int imageResource, String address, String phone, String email, String web) {
        this(name, description, imageResource, address, phone, email, web, "");
    }

    // Constructor completo con categoría
    public Place(String name, String description, int imageResource, String address, String phone, String email, String web, String category) {
        this.name = name;
        this.description = description;
        this.imageResource = imageResource;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.web = web;
        this.category = category;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getImageResource() { return imageResource; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getWeb() { return web; }
    public String getCategory() { return category; }
}