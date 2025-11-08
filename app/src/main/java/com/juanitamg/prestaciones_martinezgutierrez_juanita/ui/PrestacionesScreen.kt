package com.juanitamg.prestaciones_martinezgutierrez_juanita.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import com.juanitamg.prestaciones_martinezgutierrez_juanita.viewmodel.PrestacionesViewModel

@Composable
fun PrestacionesScreen(viewModel: PrestacionesViewModel) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            text = "Calculadora de Prestaciones Sociales",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = viewModel.salario,
            onValueChange = { viewModel.salario = it },
            label = { Text("Salario mensual") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = viewModel.dias,
            onValueChange = { viewModel.dias = it },
            label = { Text("Días trabajados (1 - 360)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = viewModel.recibeAuxilio,
                onCheckedChange = { viewModel.recibeAuxilio = it }
            )
            Text(text = "¿Recibe auxilio de transporte?")
        }

        Spacer(modifier = Modifier.height(16.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { viewModel.calcular() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Calcular")
            }

            OutlinedButton(
                onClick = { viewModel.limpiar() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Limpiar")
            }
        }


        if (viewModel.calculado) {

            Spacer(modifier = Modifier.height(24.dp))

            Divider()

            Text(
                text = "RESULTADOS",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            )

            Divider()

            Spacer(modifier = Modifier.height(16.dp))

            Text("Prima de Servicios: ${viewModel.formatoCOP(viewModel.resultado.prima)}")
            Text("Cesantías: ${viewModel.formatoCOP(viewModel.resultado.cesantias)}")
            Text("Intereses / Cesantías: ${viewModel.formatoCOP(viewModel.resultado.interesesCesantias)}")
            Text("Vacaciones: ${viewModel.formatoCOP(viewModel.resultado.vacaciones)}")

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "TOTAL PRESTACIONES: ${viewModel.formatoCOP(viewModel.resultado.total)}",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
