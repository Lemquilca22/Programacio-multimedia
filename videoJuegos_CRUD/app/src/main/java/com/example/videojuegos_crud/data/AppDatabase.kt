package com.example.videojuegos_crud.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Juego::class], version = 1, exportSchema = false)
//entitie=registrar la clase Juego
//version=numero de version de la base de datos
// el expostSchema es para que room no genere un JSOn del esquema.
    abstract class AppDatabase : RoomDatabase() {
    abstract fun juegoDao(): JuegoDao
    //La implementación es el codigo que hace el trabajo
    //Al ejecutar el codigo se genera una clase Appdatabase_Impl que tiene todas las consultas SQL

    companion object {
        @Volatile
        //El ? despues de AppDatabase es para decir que puede ser null
        private var INSTANCE: AppDatabase? = null
        //Genera la unia INSTANCIA ¿Pero qué es?
        //Se encarga de manener activa la unica instancia de Appdatabase mientras corre la APP



        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instancia = Room.databaseBuilder(
                    //El databaseBuilder construye la db
                    context.applicationContext,
                    AppDatabase::class.java,
                    "videojuegos.db"
                ).build()
                INSTANCE = instancia
                instancia
            }
        }
    }
}