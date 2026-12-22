package com.example.videojuegos_crud.data

import android.content.Context
//El Repository necesita el Context solo para obtener el DAO a través de AppDatabase
class JuegoRepository(context: Context) {
    //El context da acceso a la base de datos
    //Este context se pasa a Appdatabase.getInstance(context) que es necesario para abrir la base de datos

    //Guardar el DAO en una variable
    private val dao = AppDatabase.getInstance(context).juegoDao()
    //Es necesario el AppDatabase_Impl para que funcione el DAO
    //Ese".juegoDao" hace que se genere el DAO o el juegoDao_Impl que es el que hace las funciones reales
    private val prefs = Preferencias(context)


    suspend fun insertar(juego: Juego) = dao.insertar(juego)

    suspend fun actualizar(juego: Juego) = dao.actualizar(juego)

    suspend fun borrar(juego: Juego) = dao.borrar(juego)

    suspend fun obtenerTodos(): List<Juego>{
        val lista = dao.obtenerTodos()
        return if (prefs.ordenPorTitulo) lista.sortedBy { it.titulo } else lista
    }
    suspend fun buscarEnApi(query: String): List<Juego> {//Recibe el texto a buscar y devuelve una lista de Juego
        return RetrofitClient.api.obtenerJuegos()
            .filter { it.title.contains(query, ignoreCase = true) }
            .map {//convierte cada juego en formato de la API en un Juego que se puede guardar en la BD
                Juego(
                    titulo = it.title,
                    fechaLanzamiento = it.releaseDate,
                    imagenUrl = it.thumbnail,
                    descripcion = it.shortDescription,
                    plataforma = it.platform
                )
            }
    }
}