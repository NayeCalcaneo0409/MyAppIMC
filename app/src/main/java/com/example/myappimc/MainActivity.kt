package com.example.myappimc // Asegúrate de mantener TU propio paquete aquí abajo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.pow

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                PantallaIMC()
            }
        }
    }
}

@Composable
fun PantallaIMC() {
    // Estados para guardar lo que escribe el usuario y los resultados
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var resultadoImc by remember { mutableStateOf("") }
    var clasificacion by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Calculadora de IMC",
            fontSize = 28.sp,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Campo para el Peso
        OutlinedTextField(
            value = peso,
            onValueChange = { peso = it },
            label = { Text("Peso (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        )

        // Campo para la Altura
        OutlinedTextField(
            value = altura,
            onValueChange = { altura = it },
            label = { Text("Altura (metros, ej. 1.75)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp)
        )

        // Botón para Calcular
        Button(
            onClick = {
                val p = peso.toDoubleOrNull()
                val a = altura.toDoubleOrNull()

                if (p != null && a != null && a > 0) {
                    val imc = p / a.pow(2)
                    resultadoImc = String.format(java.util.Locale.US,"Tu IMC es: %.2f", imc)
                    clasificacion = "Clasificación: ${obtenerCategoria(imc)}"
                } else {
                    resultadoImc = "Por favor, ingresa datos válidos."
                    clasificacion = ""
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Calcular", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Textos para mostrar el resultado
        Text(text = resultadoImc, fontSize = 22.sp, style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = clasificacion, fontSize = 20.sp, style = MaterialTheme.typography.bodyMedium)
    }
}

// Función lógica (idéntica a la versión de consola)
fun obtenerCategoria(imc: Double): String {
    return when {
        imc < 18.5 -> "Bajo peso"
        imc in 18.5..24.9 -> "Peso normal"
        imc in 25.0..29.9 -> "Sobrepeso"
        imc in 30.0..34.9 -> "Obesidad Grado I"
        imc in 35.0..39.9 -> "Obesidad Grado II"
        else -> "Obesidad Grado III"
    }
}