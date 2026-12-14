package com.example.madericheck.model

data class User(
    val fullName: String,
    val rut: String,
    val role: String,
    val password: String,
    val lineaPrincipal: String = "Investigación"
) {
    companion object {
        val ROLES_CENAMAD = listOf(
            "Investigador/a",
            "Gestor/a de Transferencia Tecnológica",
            "Especialista en Innovación",
            "Coordinador/a de Vinculación",
            "Técnico/a de Laboratorio"
        )
    }
}