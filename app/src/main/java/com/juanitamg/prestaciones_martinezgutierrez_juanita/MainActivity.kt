package com.juanitamg.prestaciones_martinezgutierrez_juanita

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.juanitamg.prestaciones_martinezgutierrez_juanita.ui.PrestacionesScreen
import com.juanitamg.prestaciones_martinezgutierrez_juanita.viewmodel.PrestacionesViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: PrestacionesViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PrestacionesScreen(viewModel)
        }
    }
}
