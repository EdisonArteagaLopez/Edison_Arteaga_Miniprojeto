package com.example.edison_arteaga_miniprojeto

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "temperature_table")
data class TemperatureRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val value: Float,     // Aquí guardamos el 45.2, etc.
    val timestamp: String // Aquí guardamos la hora de la lectura
)