package com.example.videojuegos_crud.data

import com.google.gson.annotations.SerializedName
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class JuegoApiDto(
    //Mapear el JSOn a una clase
    val id: Int,
    val title: String,
    val thumbnail: String,
    @SerializedName("short_description") val shortDescription: String,
    val platform: String,
    @SerializedName("release_date") val releaseDate: String
    //Con SerializedName --> Renombra la variable a releaseDate
)

interface FreeToGameApi {
    @GET("api/games")
    suspend fun obtenerJuegos(): List<JuegoApiDto>
} //Poder hacer llamadas a la API

object RetrofitClient {
    val api: FreeToGameApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://www.freetogame.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FreeToGameApi::class.java)
    }
}