package com.madfrog.sample_clean_arch.infrastructure

import com.madfrog.sample_clean_arch.domain.order.Order
import com.madfrog.sample_clean_arch.domain.order.OrderId
import com.madfrog.sample_clean_arch.domain.order.OrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

class OrderRepositoryImpl : OrderRepository {
    private val database = MutableStateFlow(mutableMapOf<String, Order>())

    override fun save(order: Order) {
        database.update { current ->
            current.toMutableMap().apply {
                set(
                    order.id.value,
                    Order(
                        order.id,
                        order.status,
                        order.total
                    )
                )
            }
        }
    }

    override fun findById(id: OrderId): Order? = database.value[id.value]

    override fun getAll(): Flow<List<Order>> {
        return database.map { it.values.toList() }
    }
}