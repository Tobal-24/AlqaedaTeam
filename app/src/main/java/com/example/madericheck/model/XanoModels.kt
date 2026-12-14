package com.example.madericheck.model

import com.google.gson.annotations.SerializedName

data class XanoUser(
    val id: Int? = null,
    val rut: String,
    val nombre: String,
    val email: String,
    val password: String,
    @SerializedName("linea_principal") val lineaPrincipal: String = "Investigación"
)

data class XanoAttendance(
    val id: Int? = null,
    @SerializedName("user_rut") val userRut: String,
    @SerializedName("formatted_time") val formattedTime: String,
    val type: String,
    @SerializedName("linea_accion") val lineaAccion: String = "Investigación",
    @SerializedName("proyecto_actividad") val proyectoActividad: String = "Actividad General CENAMAD",
    @SerializedName("bitacora_nota") val bitacoraNota: String = ""
)