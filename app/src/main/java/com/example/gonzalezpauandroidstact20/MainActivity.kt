package com.example.gonzalezpauandroidstact20

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import kotlinx.coroutines.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnDownload = findViewById<Button>(R.id.btnDownload)
        val txtStatus = findViewById<TextView>(R.id.txtStatus)

        btnDownload.setOnClickListener {
            txtStatus.text = "Descarregant..."

            CoroutineScope(Dispatchers.IO).launch {

                val totalTime = (2000..6000).random()   // durada total aleatòria (2–6s)
                val steps = 10                          // 10 increments del 10%
                val stepTime = totalTime / steps        // quant triga cada pas

                for (i in 1..steps) {
                    delay(stepTime.toLong())

                    val percent = i * 10

                    withContext(Dispatchers.Main) {
                        txtStatus.text = "Descarregant... $percent%"
                    }
                }

                withContext(Dispatchers.Main) {
                    txtStatus.text = "Descarregat correctament!"
                }
            }
        }
    }
}