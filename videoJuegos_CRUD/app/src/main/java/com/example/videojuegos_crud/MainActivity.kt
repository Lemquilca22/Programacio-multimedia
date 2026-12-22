package com.example.videojuegos_crud

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.videojuegos_crud.data.Juego
import com.example.videojuegos_crud.data.JuegoRepository
import com.example.videojuegos_crud.data.Preferencias
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = JuegoRepository(applicationContext)
        val prefs = Preferencias(applicationContext)
        //Esto sustituye al contentView de Activity en Java
        setContent {
            MaterialTheme {
                MainScreen(repository, prefs)
            }
        }
    }
}
//COrrutina una tarea que espera sin bloquear
//JOB ticket para saber si la tarea sigue activa
//Un scope es como un contenedor de corrutinas

@OptIn(ExperimentalMaterial3Api::class)// Para usar Scaffold
@Composable// Marca que esto es para que dibuje una interface
fun MainScreen(repository: JuegoRepository, prefs: Preferencias) {
    val scope = rememberCoroutineScope()
    var juegos by remember { mutableStateOf<List<Juego>>(emptyList()) }
    var ordenPorTitulo by remember { mutableStateOf(prefs.ordenPorTitulo) }
    var juegoAEliminar by remember { mutableStateOf<Juego?>(null) }

    fun recargar() {
        scope.launch {
            //El scope me permite llamar funciones suspend
            juegos = repository.obtenerTodos()
        }
    }
    //Lanza una rutina y la activa = cargar la lista y redibujar la UI
    //Me quede aquí
    LaunchedEffect(ordenPorTitulo) {
        recargar()
    }

    Scaffold( //Plantilla de una pantalla (lo vi en UIX)
        topBar = {
            TopAppBar(title = { Text("Videojuegos CRUD") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                // Aquí conectaremos la búsqueda en la API en el siguiente paso
            }) {
                Icon(Icons.Default.Add, contentDescription = "Añadir")
            }
        }
    ) { innerPadding -> //Margenes aplicados a mi content
        Column(
            modifier = Modifier//width y Height en vez de match_parent
                .fillMaxSize()//Ocupar todo el espacio disponible
                .padding(innerPadding)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Ordenar por título", modifier = Modifier.weight(1f))
                Switch(
                    checked = ordenPorTitulo,
                    onCheckedChange = { activado ->
                        ordenPorTitulo = activado
                        prefs.ordenPorTitulo = activado
                    }
                )
            }

            if (juegos.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No hay juegos guardados")
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(juegos, key = { it.id }) { juego ->
                        JuegoItem(
                            juego = juego,
                            onBorrar = { juegoAEliminar = juego }
                        )
                    }
                }
            }
        }
    }

    juegoAEliminar?.let { juego ->
        AlertDialog(
            onDismissRequest = { juegoAEliminar = null },
            title = { Text("Borrar juego") },
            text = { Text("¿Seguro que quieres borrar \"${juego.titulo}\"?") },
            confirmButton = {
                TextButton(onClick = {
                    scope.launch {
                        repository.borrar(juego)
                        juegoAEliminar = null
                        juegos = repository.obtenerTodos()
                    }
                }) { Text("Borrar") }
            },
            dismissButton = {
                TextButton(onClick = { juegoAEliminar = null }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
fun JuegoItem(juego: Juego, onBorrar: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = juego.imagenUrl,
                contentDescription = juego.titulo,
                modifier = Modifier.size(72.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(juego.titulo, style = MaterialTheme.typography.titleMedium)
                Text(
                    "${juego.fechaLanzamiento.take(4)} · ${juego.plataforma}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            IconButton(onClick = onBorrar) {
                Icon(Icons.Default.Delete, contentDescription = "Borrar")
            }
        }
    }
}