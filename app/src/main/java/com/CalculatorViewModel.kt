package com.example.calculator

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import org.mozilla.javascript.Context
import org.mozilla.javascript.Scriptable
import kotlin.math.pow

class CalculatorViewModel : ViewModel() {

    private val _equationText = MutableLiveData("")
    val equationText: LiveData<String> = _equationText

    private val _resultText = MutableLiveData("0")
    val resultText: LiveData<String> = _resultText

    fun onButtonClick(btn: String) {
        Log.i("Clicked Button", btn)

        val currentEquation = _equationText.value ?: ""

        // AC — borrar todo
        if (btn == "AC") {
            _equationText.value = ""
            _resultText.value = "0"
            return
        }

        // C — eliminar el último carácter
        if (btn == "C") {
            if (currentEquation.isNotEmpty()) {
                _equationText.value = currentEquation.dropLast(1)
            }
            return
        }

        // "=" — calcular la expresión
        if (btn == "=") {
            if (currentEquation.isBlank()) return

            val balanced = balanceParentheses(currentEquation)
            val result = calculateResult(balanced)

            _resultText.value = result

            if (result != "Error") {
                _equationText.value = result
            }
            return
        }

        // El resto de los botones simplemente se agregan a la línea.
        var equationToAppend = btn
        when (btn) {
            "sin", "cos", "tan", "log", "ln" -> equationToAppend = "$btn("
            "√" -> equationToAppend = "Math.sqrt("
            "^" -> equationToAppend = "^"
            "!" -> equationToAppend = "!"
        }

        _equationText.value = currentEquation + equationToAppend
    }

    private fun balanceParentheses(expr: String): String {
        var opened = 0
        for (ch in expr) {
            if (ch == '(') opened++
            if (ch == ')') opened--
        }
        return if (opened > 0) {
            expr + ")".repeat(opened)
        } else {
            expr
        }
    }

    // factorial n! para n entero
    private fun factorial(n: Int): Long {
        if (n < 0) {
            throw IllegalArgumentException("Factorial no definido para negativos")
        }
        var result = 1L
        for (i in 1..n) {
            result *= i
        }
        return result
    }

    fun calculateResult(equation: String): String {
        val expr = equation.trim()

        // --- factorial: soporta expresiones del tipo "5!" ---
        if (expr.endsWith("!")) {
            return try {
                val numberPart = expr.removeSuffix("!")
                val n = numberPart.toInt()
                val fact = factorial(n)
                fact.toString()
            } catch (e: Exception) {
                "Error"
            }
        }

        // --- potencia a^b ---
        if (expr.contains("^")) {
            return try {
                val parts = expr.split("^")
                if (parts.size == 2) {
                    val base = parts[0].toDouble()
                    val exponent = parts[1].toDouble()
                    val value = base.pow(exponent)

                    var result = value.toString()
                    if (result.endsWith(".0")) {
                        result = result.substringBefore(".")
                    } else {
                        result = "%.6f".format(value)
                            .trimEnd('0')
                            .trimEnd('.')
                    }
                    result
                } else {
                    "Error"
                }
            } catch (e: Exception) {
                "Error"
            }
        }

        // Reemplazos seguros para logaritmos y trigonometría
        // Primero log(  → base 10, luego ln( → log natural
        val jsEquation = expr
            .replace("log(", "Math.log10(")   // log decimal
            .replace("ln(", "Math.log(")      // log natural
            .replace("sin", "Math.sin")
            .replace("cos", "Math.cos")
            .replace("tan", "Math.tan")
        // "√" ya se convierte a Math.sqrt( en onButtonClick

        val context: Context = Context.enter()
        context.optimizationLevel = -1
        val scriptable: Scriptable = context.initStandardObjects()

        var finalResult = try {
            // Definimos Math.log10 si no existe (por compatibilidad)
            context.evaluateString(
                scriptable,
                "if (!Math.log10) { Math.log10 = function(x){ return Math.log(x)/Math.LN10; } }",
                "init",
                1,
                null
            )

            context.evaluateString(
                scriptable,
                jsEquation,
                "Javascript",
                1,
                null
            ).toString()
        } catch (e: Exception) {
            Log.e("CalculatorViewModel", "Error evaluating expression: $e")
            "Error"
        } finally {
            Context.exit()
        }

        // Formatear el resultado
        if (finalResult.endsWith(".0")) {
            finalResult = finalResult.substringBefore(".")
        } else if (finalResult != "Error") {
            finalResult = finalResult.toDoubleOrNull()?.let {
                "%.6f".format(it).trimEnd('0').trimEnd('.')
            } ?: finalResult
        }

        return finalResult
    }
}
