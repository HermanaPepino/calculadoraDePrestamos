package com.example.esanworks

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.pow

@Composable
fun LoanInputScreen(onCalculate: (Double, Double, Double) -> Unit) {
    var montoStr by remember { mutableStateOf("") }
    var plazoStr by remember { mutableStateOf("") }
    var tasaStr by remember { mutableStateOf("") }
    var esAnios by remember { mutableStateOf(true) } // Requerimiento: Plazo en años o meses

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("Loan Calculator", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(20.dp))

        //Todos los valores deben ser numéricos
        TextField(
            value = montoStr,
            onValueChange = { montoStr = it },
            label = { Text("Loan amount ($)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), // Deshabilita letras
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = plazoStr,
            onValueChange = { plazoStr = it },
            label = { Text("Loan term") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        // Selector ños/meses
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = esAnios, onClick = { esAnios = true })
            Text("Years")
            RadioButton(selected = !esAnios, onClick = { esAnios = false })
            Text("Months")
        }

        TextField(
            value = tasaStr,
            onValueChange = { tasaStr = it },
            label = { Text("Interest rate per year (%)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.weight(1f))

        //BOTÓN
        Button(
            onClick = {
                val monto = montoStr.toDoubleOrNull() ?: 0.0
                val plazoInput = plazoStr.toDoubleOrNull() ?: 0.0
                val tasaAnual = tasaStr.toDoubleOrNull() ?: 0.0

                if (monto > 0 && plazoInput > 0) {
                    // Requerimiento: Conversión si el plazo es en años
                    val meses = if (esAnios) plazoInput * 12 else plazoInput
                    val tasaMensual = (tasaAnual / 12) / 100

                    // Requerimiento: Fórmula y caso tasa = 0
                    val cuota = if (tasaMensual > 0) {
                        val potencia = (1 + tasaMensual).pow(meses)
                        monto * (tasaMensual * potencia) / (potencia - 1)
                    } else {
                        monto / meses
                    }

                    val totalInteres = (cuota * meses) - monto
                    onCalculate(cuota, monto, totalInteres)
                }
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)) // Color Verde
        ) {
            Text("CALCULATE", fontWeight = FontWeight.Bold)
        }
    }
}

//PANTALLARESULTADOS
@Composable
fun LoanResultScreen(cuota: Double, monto: Double, interes: Double, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {

        //Botón Atrás
        TextButton(onClick = onBack) {
            Text("<- Atrás", color = Color.Gray, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(10.dp))
        Text("Calculation result", fontSize = 26.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(40.dp))

        //Mostrar Cuota mensual, Monto, Intereses totales
        Text("Monthly Rate", color = Color.Gray)
        Text("$${String.format("%.2f", cuota)}", fontSize = 48.sp, color = Color(0xFF4CAF50), fontWeight = FontWeight.Black)

        Spacer(modifier = Modifier.height(30.dp))

        Text("Principal amount: $${String.format("%.0f", monto)}", fontSize = 18.sp)
        Text("Total Interest: $${String.format("%.2f", interes)}", fontSize = 18.sp)
    }
}