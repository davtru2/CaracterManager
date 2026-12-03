package com.example.caractermanager.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SettingViewModel: ViewModel() {
    var tema by mutableStateOf("SISTEMA")
        private set

    var configuracionAbierta by mutableStateOf(false)
        private set

    fun cambiarTema(nuevo: String) {
        tema = nuevo
    }

    fun abrirConfiguracion() {
        configuracionAbierta = true
    }

    fun cerarConfiguracion() {
        configuracionAbierta = false
    }

}