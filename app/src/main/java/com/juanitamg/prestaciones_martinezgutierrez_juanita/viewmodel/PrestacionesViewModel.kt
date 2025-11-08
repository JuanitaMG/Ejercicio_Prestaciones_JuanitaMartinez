package com.juanitamg.prestaciones_martinezgutierrez_juanita.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.juanitamg.prestaciones_martinezgutierrez_juanita.model.PrestacionesResult
import java.text.NumberFormat
import java.util.*

class PrestacionesViewModel : ViewModel() {

    var salario by mutableStateOf("")
    var dias by mutableStateOf("")
    var recibeAuxilio by mutableStateOf(false)

    var resultado by mutableStateOf(PrestacionesResult())


    var calculado by mutableStateOf(false)


    private val SALARIO_MINIMO = 1_300_000.0
    private val AUXILIO = 162_000.0
    private val DIAS_ANO = 360.0

    fun calcular() {

        val salarioVal = salario.replace(",", "").toDoubleOrNull()
        val diasVal = dias.toDoubleOrNull()

        if (salarioVal == null || diasVal == null || diasVal <= 0 || diasVal > DIAS_ANO) {
            return
        }

        val aplicaAuxilio = salarioVal <= (SALARIO_MINIMO * 2) && recibeAuxilio
        val salarioBase = if (aplicaAuxilio) salarioVal + AUXILIO else salarioVal

        val prima = (salarioVal * diasVal) / DIAS_ANO
        val cesantias = (salarioBase * diasVal) / DIAS_ANO
        val interesesCesantias = (cesantias * diasVal * 0.12) / DIAS_ANO
        val vacaciones = (salarioVal * diasVal) / 720
        val total = prima + cesantias + interesesCesantias + vacaciones

        resultado = PrestacionesResult(prima, cesantias, interesesCesantias, vacaciones, total)

        calculado = true
    }

    fun formatoCOP(valor: Double): String {
        val formato = NumberFormat.getCurrencyInstance(Locale("es", "CO"))
        return formato.format(valor)
    }

    fun limpiar() {
        salario = ""
        dias = ""
        recibeAuxilio = false
        resultado = PrestacionesResult()
        calculado = false
    }
}
