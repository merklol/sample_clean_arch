package com.madfrog.sample_clean_arch.domain.order

import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    fun save(order: Order)
    fun findById(id: OrderId): Order?
    fun getAll(): Flow<List<Order>>
}