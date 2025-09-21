package com.upn.movil3431

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.upn.movil3431.ui.theme.Movil3431Theme
import com.upn.movil3431.viewmodels.FutbolistaViewModel

class ListaFutbolistaActivity : ComponentActivity() {
    private val viewModel: FutbolistaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Movil3431Theme {
                ListaFutbolistaScreen(
                    viewModel,
                    onRegistrarClick = {
                        val intent = Intent(this, RegistroFutbolistaActivity::class.java)
                        startActivity(intent)
                    }
                )
            }
        }
    }
}

@Composable
fun ListaFutbolistaScreen(
    viewModel: FutbolistaViewModel,
    onRegistrarClick: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.loadFutbolistas()
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Listado de Futbolistas", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(viewModel.futbolistas.size) { index ->
                val f = viewModel.futbolistas[index]
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Nombre: ${f.nombre}")
                        Text("Nacionalidad: ${f.nacionalidad}")
                        Text("Equipo: ${f.equipo}")
                    }
                }
            }
        }
        Button(
            onClick = onRegistrarClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar nuevo futbolista")
        }
    }
}