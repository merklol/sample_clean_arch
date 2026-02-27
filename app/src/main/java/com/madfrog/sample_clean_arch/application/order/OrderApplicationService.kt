package com.madfrog.sample_clean_arch.application.order

import com.madfrog.sample_clean_arch.application.events.EventDispatcher
import com.madfrog.sample_clean_arch.domain.order.Order
import com.madfrog.sample_clean_arch.domain.order.OrderId
import com.madfrog.sample_clean_arch.domain.order.OrderRepository
import com.madfrog.sample_clean_arch.domain.order.OrderStatus
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class OrderApplicationService(
    private val orderRepository: OrderRepository,
    private val eventDispatcher: EventDispatcher
) {
    // USE CASE 1
    fun placeOrder(command: PlaceOrderCommand): OrderId {
        val order = Order(
            id = OrderId(UUID.randomUUID().toString().take(5)),
            status = OrderStatus.DRAFT,
            total = command.total
        )
        order.place()
        orderRepository.save(order)
        eventDispatcher.dispatch(order.events)
        order.clearEvents()

        return order.id
    }

    // USE CASE 2
    fun cancelOrder(command: CancelOrderCommand) {
        var order = orderRepository.findById(command.orderId)
        order = order ?: error("Order not found")
        order.cancel()
        orderRepository.save(order)
        eventDispatcher.dispatch(order.events)
        order.clearEvents()
    }

    // USE CASE 3
    fun observeOrders(): Flow<List<Order>> {
        return orderRepository.getAll()
    }
}