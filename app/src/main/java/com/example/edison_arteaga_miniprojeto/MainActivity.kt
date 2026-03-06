package com.example.edison_arteaga_miniprojeto

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.io.RandomAccessFile

class MainActivity : AppCompatActivity() {

    private lateinit var tvTemp: TextView
    private lateinit var progressBar: ProgressBar // Añadimos el ProgressBar
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar vistas con los IDs de tu XML
        tvTemp = findViewById(R.id.textView)
        progressBar = findViewById(R.id.tempValue) // ID corregido según tu XML
        val btnHistory = findViewById<Button>(R.id.btnGoToHistory)

        // Iniciar el servicio (Asegúrate que esté en el Manifest)
        val serviceIntent = Intent(this, TempSensorService::class.java)
        startService(serviceIntent)


        btnHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }


        findViewById<Button>(R.id.btnCerrar).setOnClickListener {
            // Detiene el servicio si está corriendo
            stopService(Intent(this, TempSensorService::class.java))
            // Cierra la app
            finishAffinity()
        }

        updateTempTask.run()
    }

    private val updateTempTask = object : Runnable {
        override fun run() {
            val currentTemp = getCpuTemperature()
// Dentro de updateTempTask, después de calcular currentTemp:
            if (currentTemp > 60) {
                tvTemp.setTextColor(android.graphics.Color.RED)
            } else {
                tvTemp.setTextColor(android.graphics.Color.BLACK)
            }
            // Actualizamos el texto
            tvTemp.text = String.format("%.1f °C", currentTemp)

            // Actualizamos el ProgressBar visualmente (ej. de 0 a 100 grados)
            progressBar.progress = currentTemp.toInt()

            handler.postDelayed(this, 1000)
        }
    }

    private fun getCpuTemperature(): Float {
        return try {
            val reader = RandomAccessFile("/sys/class/thermal/thermal_zone0/temp", "r")
            val line = reader.readLine()
            reader.close()
            line.toFloat() / 1000f
        } catch (e: Exception) {
            0.0f
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(updateTempTask)
    }
}