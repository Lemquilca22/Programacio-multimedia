package com.example.videojuegos_crud.data

import android.content.Context

class Preferencias(context: Context) {
    private val prefs = context.applicationContext
        .getSharedPreferences("ajustes", Context.MODE_PRIVATE)

    var ordenPorTitulo: Boolean
        get() = prefs.getBoolean("orden_por_titulo", true)
        set(value) = prefs.edit().putBoolean("orden_por_titulo", value).apply()
}