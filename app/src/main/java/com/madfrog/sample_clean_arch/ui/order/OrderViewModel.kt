package com.madfrog.sample_clean_arch.ui.order

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.madfrog.sample_clean_arch.application.order.CancelOrderCommand
import com.madfrog.sample_clean_arch.application.order.OrderApplicationService
import com.madfrog.sample_clean_arch.application.order.PlaceOrderCommand
import com.madfrog.sample_clean_arch.domain.common.Money
import com.madfrog.sample_clean_arch.domain.order.OrderId
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class OrderViewModel(
    private val orderService: OrderApplicationService,
) : ViewModel() {

    val orders = orderService.observeOrders()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    private val _message = MutableStateFlow<String?>(null)
    val message = _message.asStateFlow()

    fun placeOrder() {
        viewModelScope.launch {
            try {
                val id = orderService.placeOrder(
                    PlaceOrderCommand(
                        listOf("Laptop", "Mouse"),
                        Money(1500.0)
                    )
                )
            } catch (e: Exception) {
                _message.value = "Ошибка: ${e.message}"
            }
        }
    }

    fun cancelOrder(orderId: OrderId) {
        viewModelScope.launch {
            try {
                orderService.cancelOrder(CancelOrderCommand(orderId))
            } catch (e: Exception) {
                _message.value = "Ошибка: ${e.message}"
            }
        }
    }
}