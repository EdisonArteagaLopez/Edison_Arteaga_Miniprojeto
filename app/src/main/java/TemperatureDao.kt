package com.example.edison_arteaga_miniprojeto

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TemperatureDao {
    @Insert
    suspend fun insert(record: TemperatureRecord)

    @Query("SELECT * FROM temperature_table ORDER BY id DESC LIMIT 50")
    suspend fun getAllRecords(): List<TemperatureRecord>
}