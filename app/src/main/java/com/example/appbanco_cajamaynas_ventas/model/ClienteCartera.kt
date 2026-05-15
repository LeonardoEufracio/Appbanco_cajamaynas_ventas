package com.example.appbanco_cajamaynas_ventas.model

data class ClienteCartera(
    val nombre: String,
    val dni: String,
    val tipoGestion: String,
    val estado: String,
    val direccion: String
)