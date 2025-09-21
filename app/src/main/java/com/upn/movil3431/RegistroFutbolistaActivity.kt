package com.upn.movil3431


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.upn.movil3431.ui.theme.Movil3431Theme
import com.upn.movil3431.viewmodels.FutbolistaViewModel


class RegistroFutbolistaActivity : ComponentActivity() {
    private val viewModel: FutbolistaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Movil3431Theme {
                RegistroFutbolistaScreen(
                    viewModel = viewModel,
                    onRegistroExitoso = { finish() }  //  Cierra esta Activity y vuelve a la lista
                )
            }
        }
    }
}

@Composable
fun RegistroFutbolistaScreen(
    viewModel: FutbolistaViewModel,
    onRegistroExitoso: () -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var nacionalidad by remember { mutableStateOf("") }
    var equipo by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(value = nacionalidad, onValueChange = { nacionalidad = it }, label = { Text("Nacionalidad") })
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(value = equipo, onValueChange = { equipo = it }, label = { Text("Equipo") })
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                viewModel.addFutbolista(nombre, nacionalidad, equipo)
                onRegistroExitoso()  // Llamamos para cerrar y volver
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar Futbolista")
        }
    }
}