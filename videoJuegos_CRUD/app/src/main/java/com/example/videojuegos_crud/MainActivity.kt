package com.example.videojuegos_crud

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
    // NUEVO: controla si el diálogo de búsqueda en API está abierto
    var mostrarBuscar by remember { mutableStateOf(false) }
    // NUEVO: guarda el juego que se está editando (null = no hay edición)
    var juegoEditar by remember { mutableStateOf<Juego?>(null) }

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
                //Al hacer click se abre BuscarJuegoDialog
                mostrarBuscar = true // abre el diálogo de búsqueda en la API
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
                Text("Ordenar por título", modifier = Modifier.weight(1f))//Ocupa todo el sobrante de la fila
                Switch(
                    //Aquí se ve el estado, si está activo o no
                    //Si se activa se aplican las preferencias
                    checked = ordenPorTitulo,
                    onCheckedChange = { activado ->
                        ordenPorTitulo = activado
                        prefs.ordenPorTitulo = activado
                    }
                )
            }

            if (juegos.isEmpty()) {
                Box(//Es un contenedor
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No hay juegos guardados")
                }
            } else {//LazyColumn se comporta como Recycler view
                //Solo dibuja las filas visibles, o sea las que caben en una pantalla antes de hacer scroll
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(juegos, key = { it.id }) { juego ->
                        JuegoItem(//dibuja una fila de la lista(Juego)
                            juego = juego,
                            onClick = { juegoEditar = juego }, // NUEVO: al pulsar fila se abre edición
                            onBorrar = { juegoAEliminar = juego }
                        )
                    }
                }
            }
        }
    }

    juegoAEliminar?.let { juego ->//Es una condicional para abrir el dialogo (Texto)

        AlertDialog(
            onDismissRequest = { juegoAEliminar = null },//Lo que pasa si tocamos fuera del texto o cerrar
            title = { Text("Borrar juego") },
            text = { Text("¿Seguro que quieres borrar \"${juego.titulo}\"?") },
            confirmButton = {//Lanza una corrutina ::D
                TextButton(onClick = {
                    scope.launch {
                        repository.borrar(juego)
                        juegoAEliminar = null
                        juegos = repository.obtenerTodos()
                    }
                }) { Text("Borrar") }
            },
            dismissButton = {//Cancela y cierra el dialogo
                TextButton(onClick = { juegoAEliminar = null }) { Text("Cancelar") }
            }
        )
    }


    if (mostrarBuscar) {
        BuscarJuegoDialog(
            repository = repository,
            onDismiss = { mostrarBuscar = false }, // cierra sin guardar
            onGuardado = {
                mostrarBuscar = false
                recargar() // recarga la lista para ver el juego nuevo
            }
        )
    }


    juegoEditar?.let { juego ->
        EditarJuegoDialog(
            juego = juego,
            onDismiss = { juegoEditar = null },
            onGuardar = { actualizado ->
                scope.launch {
                    repository.actualizar(actualizado)
                    juegoEditar = null
                    recargar()
                }
            }
        )
    }

}

@Composable
fun JuegoItem(juego: Juego, onClick: () -> Unit, onBorrar: () -> Unit) {
    Card(//Tarjeta
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .clickable { onClick() } //toda la tarjeta es pulsable para editar
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(//Libreria para cargar imagenes y pintarlas
                model = juego.imagenUrl,
                contentDescription = juego.titulo,
                modifier = Modifier.size(72.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(12.dp))//Espacio en blanco entre elementos
            Column(modifier = Modifier.weight(1f)) {
                Text(juego.titulo, style = MaterialTheme.typography.titleMedium)
                Text(
                    "${juego.fechaLanzamiento.take(4)} · ${juego.plataforma}",//Toma 4 primeros caracteres
                    //SOLO para tomar el año
                    style = MaterialTheme.typography.bodySmall
                )
            }
            IconButton(onClick = onBorrar) {
                Icon(Icons.Default.Delete, contentDescription = "Borrar")
            }
        }
    }
}

@Composable
fun BuscarJuegoDialog(
    repository: JuegoRepository,
    onDismiss: () -> Unit,
    onGuardado: () -> Unit
) {
    val scope = rememberCoroutineScope()
    var texto by remember { mutableStateOf("") }
    var resultados by remember { mutableStateOf<List<Juego>>(emptyList()) }
    var buscando by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Buscar juego en API") },
        text = {
            Column {
                OutlinedTextField(
                    value = texto,
                    onValueChange = { texto = it },
                    label = { Text("Título") },
                    singleLine = true
                )
                Spacer(Modifier.height(8.dp))
                Button(
                    //Boton para actualizar resultados
                    onClick = {
                        scope.launch {
                            buscando = true
                            resultados = repository.buscarEnApi(texto)
                            Log.d("API_DEBUG", "Resultados para '$texto': ${resultados.size}")
                            buscando = false
                        }
                    },
                    enabled = texto.isNotBlank() && !buscando
                ) { Text(if (buscando) "Buscando..." else "Buscar") }
                var buscado by remember { mutableStateOf(false) } //sabemos si ya se buscó al menos una vez
                LazyColumn(modifier = Modifier.heightIn(max = 250.dp)) {
                    items(resultados, key = { it.titulo }) { juego ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    scope.launch {
                                        repository.insertar(juego) // guarda en Room
                                        onGuardado()
                                    }
                                }
                                .padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AsyncImage(
                                model = juego.imagenUrl,
                                contentDescription = null,
                                modifier = Modifier.size(48.dp),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(juego.titulo, modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cerrar") }
        }
    )
}

@Composable
fun EditarJuegoDialog(
    juego: Juego,
    onDismiss: () -> Unit,
    onGuardar: (Juego) -> Unit
) {
    var titulo by remember { mutableStateOf(juego.titulo) }
    var fecha by remember { mutableStateOf(juego.fechaLanzamiento) }
    var plataforma by remember { mutableStateOf(juego.plataforma) }
    var descripcion by remember { mutableStateOf(juego.descripcion) }
    var imagenUrl by remember { mutableStateOf(juego.imagenUrl) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Editar juego") },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                OutlinedTextField(titulo, { titulo = it }, label = { Text("Título") })
                OutlinedTextField(fecha, { fecha = it }, label = { Text("Fecha lanzamiento") })
                OutlinedTextField(plataforma, { plataforma = it }, label = { Text("Plataforma") })
                OutlinedTextField(descripcion, { descripcion = it }, label = { Text("Descripción") })
                OutlinedTextField(imagenUrl, { imagenUrl = it }, label = { Text("URL imagen") })
            }
        },
        confirmButton = {
            TextButton(onClick = {
                onGuardar(juego.copy(//Crea una copia del Juego con los cambios que es necesario para el update
                    titulo = titulo,
                    fechaLanzamiento = fecha,
                    plataforma = plataforma,
                    descripcion = descripcion,
                    imagenUrl = imagenUrl
                ))
            }) { Text("Guardar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}
