package com.example.calculator

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.platform.LocalConfiguration
import androidx.lifecycle.ViewModelProvider
import com.example.calculator.ui.theme.CalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // crea una instancia de ViewModel (persiste cuando se gira la pantalla)
        val calculatorViewModel = ViewModelProvider(this)[CalculatorViewModel::class.java]

       // enableEdgeToEdge()

        setContent {
            CalculatorTheme {

                val configuration = LocalConfiguration.current

                if (configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
                    // MODO HORIZONTAL → calculadora profesional
                    HorizontalCalculator(viewModel = calculatorViewModel)
                } else {
                    // MODO VERTICAL → calculadora básica
                    Calculator(viewModel = calculatorViewModel)
                }
            }
        }
    }
}
