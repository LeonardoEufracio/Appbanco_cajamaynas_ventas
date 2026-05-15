package com.example.appbanco_cajamaynas_ventas.view.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AssignmentInd
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.PendingActions
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appbanco_cajamaynas_ventas.model.ClienteCartera
import com.example.appbanco_cajamaynas_ventas.viewmodel.CarteraViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarteraDiariaScreen(
    viewModel: CarteraViewModel,
    onLogout: () -> Unit
) {
    val rojoBase = Color(0xFFC62828)
    val rojoOscuro = Color(0xFF8E0000)
    val fondoClaro = Color(0xFFFFF5F5)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Cartera diaria",
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(
                        onClick = { onLogout() }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = "Cerrar sesión"
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = rojoBase,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(fondoClaro)
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp)
            ) {
                Text(
                    text = "Portal Oficial de Crédito",
                    fontSize = 15.sp,
                    color = rojoOscuro,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = "Caja Maynas",
                    fontSize = 26.sp,
                    color = rojoBase,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ResumenCard(
                        modifier = Modifier.weight(1f),
                        titulo = "Total",
                        valor = viewModel.totalVisitas.toString(),
                        icono = Icons.Default.Today,
                        colorPrincipal = rojoBase
                    )

                    ResumenCard(
                        modifier = Modifier.weight(1f),
                        titulo = "Pendientes",
                        valor = viewModel.visitasPendientes.toString(),
                        icono = Icons.Default.PendingActions,
                        colorPrincipal = Color(0xFFFF9800)
                    )

                    ResumenCard(
                        modifier = Modifier.weight(1f),
                        titulo = "Visitados",
                        valor = viewModel.visitasRealizadas.toString(),
                        icono = Icons.Default.CheckCircle,
                        colorPrincipal = Color(0xFF2E7D32)
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Clientes asignados para hoy",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = rojoOscuro
                )

                Spacer(modifier = Modifier.height(10.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(viewModel.clientes) { cliente ->
                        ClienteCarteraItem(cliente = cliente)
                    }
                }
            }
        }
    }
}

@Composable
fun ResumenCard(
    modifier: Modifier = Modifier,
    titulo: String,
    valor: String,
    icono: ImageVector,
    colorPrincipal: Color
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorPrincipal
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icono,
                contentDescription = titulo,
                tint = Color.White
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = valor,
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = titulo,
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun ClienteCarteraItem(
    cliente: ClienteCartera
) {
    val rojoBase = Color(0xFFC62828)
    val rojoOscuro = Color(0xFF8E0000)

    val estadoColor = when (cliente.estado) {
        "Visitado" -> Color(0xFF2E7D32)
        else -> Color(0xFFFF9800)
    }

    val gestionColor = when (cliente.tipoGestion) {
        "Renovación" -> rojoBase
        "Nuevo" -> Color(0xFF1565C0)
        else -> Color(0xFF6A1B9A)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Cliente",
                    tint = rojoBase
                )

                Column(
                    modifier = Modifier
                        .padding(start = 10.dp)
                        .weight(1f)
                ) {
                    Text(
                        text = cliente.nombre,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = rojoOscuro
                    )

                    Text(
                        text = "DNI: ${cliente.dni}",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Dirección",
                    tint = Color.Gray
                )

                Text(
                    text = cliente.direccion,
                    modifier = Modifier.padding(start = 6.dp),
                    fontSize = 13.sp,
                    color = Color.DarkGray
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = false,
                    onClick = {},
                    label = {
                        Text(
                            text = cliente.tipoGestion,
                            color = gestionColor,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.AssignmentInd,
                            contentDescription = "Gestión",
                            tint = gestionColor
                        )
                    }
                )

                FilterChip(
                    selected = false,
                    onClick = {},
                    label = {
                        Text(
                            text = cliente.estado,
                            color = estadoColor,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = if (cliente.estado == "Visitado") {
                                Icons.Default.CheckCircle
                            } else {
                                Icons.Default.Route
                            },
                            contentDescription = "Estado",
                            tint = estadoColor
                        )
                    }
                )
            }
        }
    }
}