package com.example.edison_arteaga_miniprojeto

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val rvHistory = findViewById<RecyclerView>(R.id.rvHistory)
        val btnBack = findViewById<Button>(R.id.btnBack)

        rvHistory.layoutManager = LinearLayoutManager(this)

        // Cargamos los datos de SQLite usando Coroutines
        lifecycleScope.launch {
            val db = AppDatabase.getDatabase(applicationContext)
            val records = db.temperatureDao().getAllRecords()
            rvHistory.adapter = TemperatureAdapter(records)
        }

        btnBack.setOnClickListener {
            finish() // Cierra esta pantalla y vuelve al Monitor (MainActivity)
        }
    }
}