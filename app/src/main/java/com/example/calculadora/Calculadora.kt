package com.example.calculadora

import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale
import kotlin.math.*

class Calculadora {

    var num1: String = ""
    var operador: String = ""
    var num2: String = ""
    var textoPrevio: String = ""
    var resultadoMostrado: Boolean = false

    val textoResultado: String
        get() = if (operador.isEmpty() || num2.isEmpty()) {
            num1.ifEmpty { "0" }
        } else {
            num2
        }

    fun agregarNumero(digito: String) {
        if (resultadoMostrado) {
            limpiar()
        }

        if (operador.isEmpty()) {
            num1 = actualizarEntrada(num1, digito)
        } else {
            num2 = actualizarEntrada(num2, digito)
        }
    }

    fun agregarPunto() {
        if (resultadoMostrado) {
            limpiar()
            num1 = "0."
            return
        }

        if (operador.isEmpty()) {
            if (num1.isEmpty()) num1 = "0."
            else if (!num1.contains(".")) num1 += "."
        } else {
            if (num2.isEmpty()) num2 = "0."
            else if (!num2.contains(".")) num2 += "."
        }
    }

    fun cambiarSigno() {
        if (num1 == "Error") {
            limpiar()
            return
        }

        if (operador.isEmpty()) {
            if (num1.isEmpty() || num1 == "0") return
            num1 = if (num1.startsWith("-")) num1.substring(1) else "-$num1"
        } else {
            if (num2.isEmpty() || num2 == "0") return
            num2 = if (num2.startsWith("-")) num2.substring(1) else "-$num2"
        }
    }

    fun seleccionarOperador(nuevoOperador: String) {
        if (num1 == "Error") {
            limpiar()
            return
        }

        if (num1.isEmpty()) {
            num1 = "0"
        }

        if (operador.isNotEmpty() && num2.isNotEmpty()) {
            calcular()
            if (num1 == "Error") return
        }

        operador = nuevoOperador
        textoPrevio = "$num1 $operador"
        resultadoMostrado = false
    }

    fun aplicarPorcentaje() {
        if (num1 == "Error") {
            limpiar()
            return
        }

        if (operador.isEmpty()) {
            val valor = num1.toDoubleOrNull() ?: return
            num1 = formatearNumero(valor / 100.0)
        } else {
            val n1 = num1.toDoubleOrNull() ?: return
            val n2 = num2.toDoubleOrNull() ?: return
            val valor = if (operador == "+" || operador == "-") (n1 * n2) / 100.0 else n2 / 100.0
            num2 = formatearNumero(valor)
        }
    }

    fun limpiar() {
        num1 = ""
        operador = ""
        num2 = ""
        textoPrevio = ""
        resultadoMostrado = false
    }

    fun borrarUltimo() {
        if (resultadoMostrado || num1 == "Error") {
            limpiar()
            return
        }

        when {
            num2.isNotEmpty() -> {
                num2 = num2.dropLast(1)
                if (num2 == "-") num2 = ""
            }
            operador.isNotEmpty() -> {
                operador = ""
                textoPrevio = ""
            }
            num1.isNotEmpty() -> {
                num1 = num1.dropLast(1)
                if (num1 == "-") num1 = ""
            }
        }
    }

    fun calcular() {
        if (num1.isEmpty() || operador.isEmpty() || num2.isEmpty()) return

        val n1 = num1.toDoubleOrNull()
        val n2 = num2.toDoubleOrNull()
        if (n1 == null || n2 == null) {
            mostrarError()
            return
        }

        val resultado = when (operador) {
            "+" -> n1 + n2
            "-" -> n1 - n2
            "×", "*" -> n1 * n2
            "÷", "/" -> {
                if (n2 == 0.0) {
                    textoPrevio = "$num1 $operador $num2"
                    mostrarError()
                    return
                }
                n1 / n2
            }
            "^" -> n1.pow(n2)
            else -> return
        }

        if (resultado.isNaN() || resultado.isInfinite()) {
            textoPrevio = "$num1 $operador $num2"
            mostrarError()
            return
        }

        textoPrevio = "$num1 $operador $num2"
        num1 = formatearNumero(resultado)
        operador = ""
        num2 = ""
        resultadoMostrado = true
    }

    fun aplicarFuncionCientifica(funcion: String) {
        if (num1 == "Error") {
            limpiar()
            return
        }

        val textoActivo = if (operador.isEmpty()) num1.ifEmpty { "0" } else num2.ifEmpty { "0" }
        val valor = textoActivo.toDoubleOrNull()
        if (valor == null) {
            mostrarError()
            return
        }

        val resultado = calcularUnaria(funcion, valor)
        if (resultado == null || resultado.isNaN() || resultado.isInfinite()) {
            mostrarError()
            return
        }

        val resultadoFormateado = formatearNumero(resultado)
        if (operador.isEmpty()) {
            textoPrevio = "$funcion($textoActivo)"
            num1 = resultadoFormateado
            resultadoMostrado = true
        } else {
            textoPrevio = "$num1 $operador $funcion($textoActivo)"
            num2 = resultadoFormateado
        }
    }

    fun insertarPi() {
        val piFormateado = formatearNumero(PI)
        if (resultadoMostrado && operador.isEmpty()) {
            limpiar()
        }

        if (operador.isEmpty()) {
            num1 = piFormateado
            textoPrevio = "π"
            resultadoMostrado = true
        } else {
            num2 = piFormateado
            textoPrevio = "$num1 $operador π"
        }
    }

    private fun actualizarEntrada(actual: String, digito: String): String {
        if (actual == "0") return digito
        if (actual.replace("-", "").replace(".", "").length >= 15) return actual
        return actual + digito
    }

    private fun calcularUnaria(funcion: String, valor: Double): Double? = when (funcion) {
        "sin" -> sin(Math.toRadians(valor))
        "cos" -> cos(Math.toRadians(valor))
        "tan" -> tan(Math.toRadians(valor))
        "√" -> if (valor < 0.0) null else sqrt(valor)
        "x²" -> valor * valor
        "log" -> if (valor <= 0.0) null else log10(valor)
        "ln" -> if (valor <= 0.0) null else ln(valor)
        "n!" -> calcularFactorial(valor)
        else -> null
    }

    private fun calcularFactorial(valor: Double): Double? {
        if (valor < 0.0 || valor != floor(valor) || valor > 20.0) return null
        var fact = 1.0
        for (i in 2..valor.toLong()) {
            fact *= i
        }
        return fact
    }

    private fun formatearNumero(num: Double): String {
        val df = DecimalFormat("#.########", DecimalFormatSymbols(Locale.US))
        return df.format(num)
    }

    private fun mostrarError() {
        num1 = "Error"
        operador = ""
        num2 = ""
        resultadoMostrado = true
    }
}
