package com.example.videojuegos_crud.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
//Indicar que esta interfaz tiene consultas de la db
interface JuegoDao {
//Esto (Interface) lo genera room
    @Insert
    suspend fun insertar(juego: Juego)
    //suspend es una funcion de KT para hacer una corrutina
    //Trabaja en un hilo de fondo para que no se pare el Hilo principal UI
    @Update
    suspend fun actualizar(juego: Juego)

    @Delete
    suspend fun borrar(juego: Juego)
    //Este es el unico que lleva query porque es una consulta que quiero hacer manualmente
    //Room ya tiene los suyos por default.
    @Query("SELECT * FROM juegos ORDER BY titulo ASC")
    suspend fun obtenerTodos(): List<Juego>
}