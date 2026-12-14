package com.example.madericheck.ui

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.madericheck.R
import com.example.madericheck.model.AttendanceRecord

class AttendanceAdapter(private val records: List<AttendanceRecord>) :
    RecyclerView.Adapter<AttendanceAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvEmployeeId: TextView = view.findViewById(R.id.tvRecordEmployeeId)
        val tvTimestamp: TextView = view.findViewById(R.id.tvRecordTimestamp)
        val tvType: TextView = view.findViewById(R.id.tvRecordType)
        val tvEje: TextView = view.findViewById(R.id.tvRecordEje)
        val tvProyecto: TextView = view.findViewById(R.id.tvRecordProyecto)
        val tvBitacora: TextView = view.findViewById(R.id.tvRecordBitacora)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_attendance_record, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val record = records[position]
        holder.tvEmployeeId.text = "Colaborador: ${record.employeeId}"
        holder.tvTimestamp.text = record.timestamp
        holder.tvType.text = record.type
        holder.tvEje.text = "Eje: ${record.lineaAccion}"
        holder.tvProyecto.text = "Proyecto: ${record.proyectoActividad}"

        if (record.bitacoraNota.isNotBlank()) {
            holder.tvBitacora.visibility = View.VISIBLE
            holder.tvBitacora.text = "Bitácora: ${record.bitacoraNota}"
        } else {
            holder.tvBitacora.visibility = View.GONE
        }

        if (record.type == "ENTRADA") {
            holder.tvType.setBackgroundColor(Color.parseColor("#1B5E20")) // Verde Bosque CENAMAD
        } else {
            holder.tvType.setBackgroundColor(Color.parseColor("#8D5B2C")) // Tono Madera CENAMAD
        }
    }

    override fun getItemCount(): Int = records.size
}