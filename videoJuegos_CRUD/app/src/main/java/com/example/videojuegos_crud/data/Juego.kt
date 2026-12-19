package com.example.videojuegos_crud.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "juegos")
// Entity sirve para definir que está clase actua tmb como una tabla en la DB
data class Juego(
    @PrimaryKey(autoGenerate = true)// Este decorador va para el id: que esta abajo y sea autogenerate.
    //val es como un final en java -- Estos atributos son solo para leer
    val id: Long = 0,
    val titulo: String,
    val fechaLanzamiento: String,
    val imagenUrl: String,
    val descripcion: String,
    val plataforma: String
)