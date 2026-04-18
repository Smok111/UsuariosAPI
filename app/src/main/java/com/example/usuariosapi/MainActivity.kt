package com.example.usuariosapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                UsuariosScreen()
            }
        }
    }
}

@Composable
fun UsuariosScreen() {git --version
    var usuarios by remember { mutableStateOf<List<Usuario>>(emptyList()) }
    var cargando by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        try {
            val respuesta = withContext(Dispatchers.IO) {
                RetrofitClient.apiService.getUsuarios()
            }
            usuarios = respuesta
        } catch (e: Exception) {
            error = e.message ?: "Error"
        } finally {
            cargando = false
        }
    }

    when {
        cargando -> {
            Text("Cargando usuarios...", modifier = Modifier.padding(16.dp))
        }

        error.isNotEmpty() -> {
            Text("Error: $error", modifier = Modifier.padding(16.dp))
        }

        else -> {
            LazyColumn {
                items(usuarios) { usuario ->
                    UsuarioItem(usuario)
                }
            }
        }
    }
}

@Composable
fun UsuarioItem(usuario: Usuario) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "ID: ${usuario.id}")
            Text(text = "Nombre: ${usuario.name}")
            Text(text = "Email: ${usuario.email}")
        }
    }
}
