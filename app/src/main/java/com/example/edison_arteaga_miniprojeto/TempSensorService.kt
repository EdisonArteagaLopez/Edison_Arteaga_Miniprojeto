package com.example.edison_arteaga_miniprojeto

import android.app.Service
import android.content.Intent
import android.os.IBinder
import kotlinx.coroutines.*
import java.io.RandomAccessFile
import java.text.SimpleDateFormat
import java.util.*

class TempSensorService : Service() {

    private val serviceScope = CoroutineScope(Dispatchers.IO + Job())

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // Iniciamos el bucle de recolección de datos
        startCollectingData()
        return START_STICKY
    }

    private fun startCollectingData() {
        serviceScope.launch {
            val db = AppDatabase.getDatabase(applicationContext)
            val dao = db.temperatureDao()

            while (isActive) {
                val temp = getCpuTemperature()
                val timestamp = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())

                // Guardamos en SQLite
                dao.insert(TemperatureRecord(value = temp, timestamp = timestamp))

                // Esperamos 5 segundos antes de la siguiente lectura
                delay(5000)
            }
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
        serviceScope.cancel() // Detenemos la recolección al cerrar el servicio
    }
}