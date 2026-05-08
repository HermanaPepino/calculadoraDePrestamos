package com.example.esanworks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.esanworks.ui.theme.EsanWorksTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EsanWorksTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Calculadora()
                }
            }
        }
    }
}
@Composable
fun Calculadora() {
    //Estados para los números y el resultado
    var numero1 by remember { mutableStateOf("") }
    var numero2 by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("0") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp) // Espacio uniforme entre elementos
    ) {
        //Pantalla de resultado
        Text(
            text = "Resultado: $resultado",
            fontSize = 28.sp
        )

        //Campo 1
        TextField(
            value = numero1,
            onValueChange = { numero1 = it },
            label = { Text("Número 1") },
            modifier = Modifier.fillMaxWidth(),
            // Esto deshabilita el teclado de letras y pone el numérico
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )

        //Campo 2
        TextField(
            value = numero2,
            onValueChange = { numero2 = it },
            label = { Text("Número 2") },
            modifier = Modifier.fillMaxWidth(),
            // Esto deshabilita el teclado de letras y pone el numérico
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )
        //Fila de botones con colores estándar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            //Operaciones básicas usando toDoubleOrNull para evitar errores
            Button(modifier = Modifier.weight(1f), onClick = {
                resultado = ((numero1.toDoubleOrNull() ?: 0.0) + (numero2.toDoubleOrNull() ?: 0.0)).toString()
            }) { Text("+") }

            Button(modifier = Modifier.weight(1f), onClick = {
                resultado = ((numero1.toDoubleOrNull() ?: 0.0) - (numero2.toDoubleOrNull() ?: 0.0)).toString()
            }) { Text("-") }

            Button(modifier = Modifier.weight(1f), onClick = {
                resultado = ((numero1.toDoubleOrNull() ?: 0.0) * (numero2.toDoubleOrNull() ?: 0.0)).toString()
            }) { Text("*") }

            Button(modifier = Modifier.weight(1f), onClick = {
                val n2 = numero2.toDoubleOrNull() ?: 0.0
                resultado = if (n2 != 0.0) ((numero1.toDoubleOrNull() ?: 0.0) / n2).toString() else "Error"
            }) { Text("/") }
        }
        //Botón de limpiar con color estándar (quitamos el color de error/rojo)
        Button(
            onClick = {
                numero1 = ""
                numero2 = ""
                resultado = "0"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Limpiar")
        }
    }
}