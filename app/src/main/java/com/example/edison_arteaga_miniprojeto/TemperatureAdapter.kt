package com.example.edison_arteaga_miniprojeto


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TemperatureAdapter(private var records: List<TemperatureRecord>) :
    RecyclerView.Adapter<TemperatureAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTimestamp: TextView = view.findViewById(R.id.tvTimestamp)
        val tvValue: TextView = view.findViewById(R.id.tvValue)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_temp, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val record = records[position]
        holder.tvTimestamp.text = record.timestamp
        holder.tvValue.text = String.format("%.1f °C", record.value)
    }

    override fun getItemCount() = records.size

    // Método para actualizar la lista cuando los datos cambien
    fun updateData(newRecords: List<TemperatureRecord>) {
        this.records = newRecords
        notifyDataSetChanged()
    }
}