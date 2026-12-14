package com.example.madericheck.model

data class AttendanceRecord(
    val employeeId: String,
    val type: String,
    val timestamp: String,
    val location: String = "Laboratorio Central - CENAMAD",
    val lineaAccion: String = "Investigación",
    val proyectoActividad: String = "Proyecto General CENAMAD",
    val bitacoraNota: String = ""
) {
    companion object {
        val EJES_CENAMAD = listOf(
            "Investigación",
            "Transferencia Tecnológica",
            "Innovación",
            "Vinculación con el Medio"
        )
    }
}