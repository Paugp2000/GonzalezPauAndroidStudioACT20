package com.example.gonzalezpauandroidstact20

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import kotlinx.coroutines.*

class MainActivity : AppCompatActivity() {
    private val activityScope = CoroutineScope(Dispatchers.Main)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnDownload = findViewById<Button>(R.id.btnDownload)
        val txtStatus = findViewById<TextView>(R.id.txtStatus)

        btnDownload.setOnClickListener {
            txtStatus.text = "Descarregant..."

           activityScope.launch {

                val totalTime = (2000..6000).random()   // durada total aleatòria (2–6s)
                val steps = 10                          // 10 increments del 10%
                val stepTime = totalTime / steps        // quant triga cada pas

                for (i in 1..steps) {
                    withContext(Dispatchers.IO) {
                        delay(stepTime.toLong())
                    }

                    val percent = i * 10

                        txtStatus.text = "Descarregant... $percent%"
                }


                    txtStatus.text = "Descarregat correctament!"
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        activityScope.cancel()
    }
}