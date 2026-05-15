package com.example.appbanco_cajamaynas_ventas.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class AuthOficialViewModel : ViewModel() {

    var codigoEmpleado by mutableStateOf("")
        private set

    var contrasena by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(false)
        private set

    var loginSuccess by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun onCodigoEmpleadoChange(value: String) {
        codigoEmpleado = value
        errorMessage = null
    }

    fun onContrasenaChange(value: String) {
        contrasena = value
        errorMessage = null
    }

    fun login() {
        isLoading = true
        errorMessage = null

        // Credenciales hardcodeadas para S9
        if (codigoEmpleado == "OF001" && contrasena == "123456") {
            loginSuccess = true
        } else {
            errorMessage = "Código de empleado o contraseña incorrectos"
            loginSuccess = false
        }

        isLoading = false
    }

    fun resetLoginState() {
        loginSuccess = false
        errorMessage = null
        codigoEmpleado = ""
        contrasena = ""
    }
}