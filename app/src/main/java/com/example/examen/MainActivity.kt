package com.example.examen


import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random


class MainActivity : AppCompatActivity() {

    private lateinit var btnIniciar: Button
    private lateinit var btnRendirse: Button
    private lateinit var edtRonda: TextView
    private lateinit var lyRojo: LinearLayout
    private lateinit var lyVerde: LinearLayout
    private lateinit var lyAzul: LinearLayout
    private lateinit var lyAmarillo: LinearLayout

    private val secuencia = mutableListOf<Int>()

    private var posicionJugador=0
    private var ronda =1
    private val handler= Handler()



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnIniciar=findViewById(R.id.btnIniciar)
        btnRendirse=findViewById(R.id.btnRendirse)
        edtRonda=findViewById(R.id.edtRonda)
        lyRojo=findViewById(R.id.ly_rojo)
        lyVerde=findViewById(R.id.ly_verde)
        lyAzul=findViewById(R.id.ly_azul)
        lyAmarillo=findViewById(R.id.ly_amarillo)

        btnIniciar.setOnClickListener {
            iniciarJuego()
        }

        btnRendirse.setOnClickListener {
            Toast.makeText(this, "¡¡¡TE RENDISTE!!!", Toast.LENGTH_SHORT).show()
            reiniciar()
        }

        lyRojo.setOnClickListener {
            verificarColor(0)
        }

        lyVerde.setOnClickListener {
            verificarColor(1)
        }

        lyAzul.setOnClickListener {
            verificarColor(2)
        }

        lyAmarillo.setOnClickListener {
            verificarColor(3)
        }
        }
    private fun iniciarJuego(){
        secuencia.clear()
        ronda = 1
        edtRonda.setText("1")
        generarSecuencia()
        mostrarSecuencia()
    }
    private fun generarSecuencia(){
        secuencia.add(Random.nextInt(0,4))
    }
    private fun mostrarSecuencia(){
        posicionJugador =0
        var delay = 500L
        for (color in secuencia){
            handler.postDelayed({
                iluminar(color)
            }, delay)
            delay += 1000L
        }
    }
    private fun iluminar(color: Int){
        val originalColor: Int
        val layout: LinearLayout

        when(color){
            0 ->{ layout=lyRojo;
                originalColor= Color.RED
            }
            1 ->{ layout=lyVerde;
                originalColor= Color.GREEN
            }
            2 ->{ layout=lyAzul;
                originalColor= Color.BLUE
            }
            3 ->{ layout=lyAmarillo;
                originalColor= Color.YELLOW
            }
            else ->return
        }

        layout.setBackgroundColor(Color.WHITE)
        handler.postDelayed({
            layout.setBackgroundColor(originalColor)
        }, 500)
    }
    private fun verificarColor(color: Int){
        if(secuencia.size > 0){
            if (color ==
                secuencia[posicionJugador]){
                posicionJugador++
                if (posicionJugador == secuencia.size){
                    ronda++

                    edtRonda.setText(ronda.toString())
                    generarSecuencia()
                    mostrarSecuencia()
                }
            }else{
                Toast.makeText(this, "¡¡¡Fallaste!!!", Toast.LENGTH_SHORT).show()
                reiniciar()
            }
        }
        else {
            Toast.makeText(this, "¡¡¡No manches aun no iniciamos!!!", Toast.LENGTH_SHORT).show()
        }
    }
    private fun reiniciar(){
        secuencia.clear()
        posicionJugador=0
        ronda=1
        edtRonda.setText("")
    }
    }

