package com.example.practicafinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                PantallaNombre()
            }
        }
    }
}

@Composable
fun PantallaNombre() {
    var nombre by remember { mutableStateOf("") }
    var mostrarSaludo by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            if (!mostrarSaludo) {
                Text(
                    text = "Ingresa tu nombre",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
                TextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    placeholder = { Text("Escribe tu nombre") },
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        if (nombre.isNotBlank()) {
                            mostrarSaludo = true
                        }
                    }
                ) {
                    Text("Mostrar saludo")
                }
            } else {
                Text(
                    text = "¡Hola, $nombre!",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
    }
}
