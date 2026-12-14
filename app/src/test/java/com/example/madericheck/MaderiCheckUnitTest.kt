package com.example.madericheck

import com.example.madericheck.model.AttendanceRecord
import com.example.madericheck.model.XanoAttendance
import com.example.madericheck.model.XanoUser
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MaderiCheckUnitTest {

    private fun validateUserForm(rut: String, email: String, password: String): Boolean {
        if (rut.isBlank() || email.isBlank() || password.isBlank()) {
            return false
        }
        return email.contains("@") && email.contains(".")
    }

    @Test
    fun formularioConCamposVaciosDebeFallar() {
        val isValid = validateUserForm("", "investigador@cenamad.cl", "123456")
        assertFalse(isValid)
    }

    @Test
    fun formularioConCorreoInvalidoDebeFallar() {
        val isValid = validateUserForm("19.123.456-7", "correosinformatocorrecto", "123456")
        assertFalse(isValid)
    }

    @Test
    fun formularioConDatosValidosDebeAprobar() {
        val isValid = validateUserForm("19.123.456-7", "investigador@cenamad.cl", "123456")
        assertTrue(isValid)
    }

    @Test
    fun ejesEstrategicosCenamadContienenLasCuatroLineasOficiales() {
        val ejes = AttendanceRecord.EJES_CENAMAD
        assertEquals(4, ejes.size)
        assertTrue(ejes.contains("Investigación"))
        assertTrue(ejes.contains("Transferencia Tecnológica"))
        assertTrue(ejes.contains("Innovación"))
        assertTrue(ejes.contains("Vinculación con el Medio"))
    }

    @Test
    fun modeloAsistenciaXanoGuardaTrazabilidadCenamadCorrectamente() {
        val attendance = XanoAttendance(
            id = 1,
            userRut = "19.123.456-7",
            formattedTime = "13/12/2026 08:00",
            type = "ENTRADA",
            lineaAccion = "Transferencia Tecnológica",
            proyectoActividad = "Laboratorio de Construcción en Madera",
            bitacoraNota = "Ensayo estructural de vigas laminadas"
        )
        assertEquals("ENTRADA", attendance.type)
        assertEquals("19.123.456-7", attendance.userRut)
        assertEquals("Transferencia Tecnológica", attendance.lineaAccion)
        assertEquals("Laboratorio de Construcción en Madera", attendance.proyectoActividad)
        assertEquals("Ensayo estructural de vigas laminadas", attendance.bitacoraNota)
    }

    @Test
    fun modeloUsuarioXanoGuardaDatosYLineaPrincipalCorrectamente() {
        val user = XanoUser(
            id = 1,
            rut = "19.123.456-7",
            nombre = "Cristobal Abarca",
            email = "cristobal@cenamad.cl",
            password = "clave123",
            lineaPrincipal = "Investigación"
        )
        assertEquals("Cristobal Abarca", user.nombre)
        assertEquals("Investigación", user.lineaPrincipal)
    }
}