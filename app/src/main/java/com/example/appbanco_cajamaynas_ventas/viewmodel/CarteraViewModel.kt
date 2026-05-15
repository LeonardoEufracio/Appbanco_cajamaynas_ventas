package com.example.appbanco_cajamaynas_ventas.viewmodel

import androidx.lifecycle.ViewModel
import com.example.appbanco_cajamaynas_ventas.model.ClienteCartera

class CarteraViewModel : ViewModel() {

    val clientes = listOf(
        ClienteCartera(
            nombre = "Juan Pérez Rojas",
            dni = "45879632",
            tipoGestion = "Renovación",
            estado = "Pendiente",
            direccion = "Av. La Marina 245"
        ),
        ClienteCartera(
            nombre = "María López Salazar",
            dni = "74258963",
            tipoGestion = "Nuevo",
            estado = "Pendiente",
            direccion = "Jr. Amazonas 120"
        ),
        ClienteCartera(
            nombre = "Carlos Ramírez Torres",
            dni = "63524178",
            tipoGestion = "Cobranza",
            estado = "Visitado",
            direccion = "Calle Comercio 330"
        ),
        ClienteCartera(
            nombre = "Rosa Fernández Díaz",
            dni = "70124589",
            tipoGestion = "Renovación",
            estado = "Pendiente",
            direccion = "Av. Participación 580"
        ),
        ClienteCartera(
            nombre = "Luis Mendoza Vargas",
            dni = "48963215",
            tipoGestion = "Nuevo",
            estado = "Visitado",
            direccion = "Pasaje Los Cedros 115"
        )
    )

    val totalVisitas: Int
        get() = clientes.size

    val visitasPendientes: Int
        get() = clientes.count { it.estado == "Pendiente" }

    val visitasRealizadas: Int
        get() = clientes.count { it.estado == "Visitado" }
}