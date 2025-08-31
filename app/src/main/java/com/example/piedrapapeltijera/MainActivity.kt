package com.example.piedrapapeltijera

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val btnPiedra = findViewById<Button>(R.id.btnPiedra)
        val btnPapel = findViewById<Button>(R.id.btnPapel)
        val btnTijera = findViewById<Button>(R.id.btnTijera)

        val opciones = listOf("Piedra", "Papel", "Tijera")

        //Iniciamos nuestra func mvp
        fun jugar(eleccionUsuario: String) {
            val eleccionPC = opciones[Random.nextInt(opciones.size)]

            val resultado = when {
                eleccionUsuario == eleccionPC -> "Empate (Random eligió $eleccionPC)"
                (eleccionUsuario == "Piedra" && eleccionPC == "Tijera") ||
                        (eleccionUsuario == "Papel" && eleccionPC == "Piedra") ||
                        (eleccionUsuario == "Tijera" && eleccionPC == "Papel") ->
                    "Ganaste (Random cpu  eligió $eleccionPC)"
                else -> "Perdiste (Random cpu eligió $eleccionPC)"
            }

            tvResultado.text = resultado
        }


        // Eventos de los botones
        btnPiedra.setOnClickListener { jugar("Piedra") }
        btnPapel.setOnClickListener { jugar("Papel") }
        btnTijera.setOnClickListener { jugar("Tijera") }

    }
}
