package com.example.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val calc = Calculadora()

    private lateinit var tvOperacion: TextView
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvOperacion = findViewById(R.id.tv_operacion)
        tvResultado = findViewById(R.id.tv_resultado)

        // Recuperar estado al girar la pantalla
        if (savedInstanceState != null) {
            calc.num1 = savedInstanceState.getString("num1", "")
            calc.operador = savedInstanceState.getString("operador", "")
            calc.num2 = savedInstanceState.getString("num2", "")
            calc.textoPrevio = savedInstanceState.getString("textoPrevio", "")
            calc.resultadoMostrado = savedInstanceState.getBoolean("resultadoMostrado", false)
        }

        configurarNumeros()
        configurarOperadores()
        configurarAcciones()
        configurarCientifica()

        actualizarPantalla()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("num1", calc.num1)
        outState.putString("operador", calc.operador)
        outState.putString("num2", calc.num2)
        outState.putString("textoPrevio", calc.textoPrevio)
        outState.putBoolean("resultadoMostrado", calc.resultadoMostrado)
    }

    private fun configurarNumeros() {
        val ids = listOf(
            R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
            R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9
        )

        for (id in ids) {
            val boton = findViewById<Button>(id) ?: continue
            boton.setOnClickListener {
                calc.agregarNumero(boton.text.toString())
                actualizarPantalla()
            }
        }
    }

    private fun configurarOperadores() {
        val ids = listOf(
            R.id.btn_sumar, R.id.btn_restar, R.id.btn_multiplicar, R.id.btn_dividir
        )

        for (id in ids) {
            val boton = findViewById<Button>(id) ?: continue
            boton.setOnClickListener {
                calc.seleccionarOperador(boton.text.toString())
                actualizarPantalla()
            }
        }
    }

    private fun configurarAcciones() {
        findViewById<Button>(R.id.btn_punto)?.setOnClickListener {
            calc.agregarPunto()
            actualizarPantalla()
        }

        findViewById<Button>(R.id.btn_mas_menos)?.setOnClickListener {
            calc.cambiarSigno()
            actualizarPantalla()
        }

        findViewById<Button>(R.id.btn_porcentaje)?.setOnClickListener {
            calc.aplicarPorcentaje()
            actualizarPantalla()
        }

        findViewById<Button>(R.id.btn_ac)?.setOnClickListener {
            calc.limpiar()
            actualizarPantalla()
        }

        findViewById<Button>(R.id.btn_borrar)?.setOnClickListener {
            calc.borrarUltimo()
            actualizarPantalla()
        }

        findViewById<Button>(R.id.btn_igual)?.setOnClickListener {
            calc.calcular()
            actualizarPantalla()
        }
    }

    private fun configurarCientifica() {
        // Usamos ?. porque en vertical estos botones no existen (son null)
        findViewById<Button>(R.id.btn_sci_sin)?.setOnClickListener {
            calc.aplicarFuncionCientifica("sin")
            actualizarPantalla()
        }
        findViewById<Button>(R.id.btn_sci_cos)?.setOnClickListener {
            calc.aplicarFuncionCientifica("cos")
            actualizarPantalla()
        }
        findViewById<Button>(R.id.btn_sci_tan)?.setOnClickListener {
            calc.aplicarFuncionCientifica("tan")
            actualizarPantalla()
        }
        findViewById<Button>(R.id.btn_sci_raiz)?.setOnClickListener {
            calc.aplicarFuncionCientifica("√")
            actualizarPantalla()
        }
        findViewById<Button>(R.id.btn_sci_cuadrado)?.setOnClickListener {
            calc.aplicarFuncionCientifica("x²")
            actualizarPantalla()
        }
        findViewById<Button>(R.id.btn_sci_log)?.setOnClickListener {
            calc.aplicarFuncionCientifica("log")
            actualizarPantalla()
        }
        findViewById<Button>(R.id.btn_sci_ln)?.setOnClickListener {
            calc.aplicarFuncionCientifica("ln")
            actualizarPantalla()
        }
        findViewById<Button>(R.id.btn_sci_factorial)?.setOnClickListener {
            calc.aplicarFuncionCientifica("n!")
            actualizarPantalla()
        }
        findViewById<Button>(R.id.btn_sci_potencia)?.setOnClickListener {
            calc.seleccionarOperador("^")
            actualizarPantalla()
        }
        findViewById<Button>(R.id.btn_sci_pi)?.setOnClickListener {
            calc.insertarPi()
            actualizarPantalla()
        }
    }

    private fun actualizarPantalla() {
        tvOperacion.text = calc.textoPrevio
        tvResultado.text = calc.textoResultado
    }
}
