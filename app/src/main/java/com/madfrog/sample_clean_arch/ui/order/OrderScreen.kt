package com.madfrog.sample_clean_arch.ui.order

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.madfrog.sample_clean_arch.domain.order.Order
import com.madfrog.sample_clean_arch.domain.order.OrderId
import com.madfrog.sample_clean_arch.domain.order.OrderStatus

@Composable
fun OrderScreen(viewModel: OrderViewModel) {
    val orders by viewModel.orders.collectAsState()
    val message by viewModel.message.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(message) {
        val currentMessage = message
        if (currentMessage != null) {
            snackbarHostState.showSnackbar(currentMessage)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        OrderScreen(
            orders,
            paddingValues = innerPadding,
            onPlaceOrder = { viewModel.placeOrder() },
            onCancelOrder = { viewModel.cancelOrder(it) }
        )
    }
}

@Composable
fun OrderScreen(
    orders: List<Order>,
    paddingValues: PaddingValues,
    onPlaceOrder: () -> Unit,
    onCancelOrder: (OrderId) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(16.dp)
    ) {
        Text(text = "Управление заказами", style = typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { onPlaceOrder() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Создать новый заказ")
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "Список заказов:", style = typography.titleMedium)
        LazyColumn {
            items(orders) { order ->
                OrderItem(
                    order = order,
                    onCancel = { onCancelOrder(order.id) }
                )
            }
        }
    }
}

@Composable
fun OrderItem(order: Order, onCancel: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = "ID: ${order.id.value}", style = typography.labelSmall)
                Text(text = "Статус: ${order.status}", style = typography.bodyMedium)
                Text(
                    text = "Сумма: ${order.total.value}",
                    style = typography.bodySmall
                )
            }

            when (order.status) {
                OrderStatus.DRAFT -> {}
                OrderStatus.PLACED -> {
                    Button(
                        onClick = onCancel,
                        colors = ButtonDefaults.buttonColors(containerColor = colorScheme.error)
                    ) {
                        Text("Отменить")
                    }
                }

                OrderStatus.CANCELLED -> {
                    Text("Отменен")
                }
            }
        }
    }
}