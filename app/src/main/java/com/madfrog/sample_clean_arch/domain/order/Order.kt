package com.madfrog.sample_clean_arch.domain.order

import com.madfrog.sample_clean_arch.domain.common.DomainEvent
import com.madfrog.sample_clean_arch.domain.common.Money

class Order(
    val id: OrderId,
    var status: OrderStatus,
    var total: Money
) {
    private val _events = mutableListOf<DomainEvent>()
    val events: List<DomainEvent> get() = _events.toList()

    fun place() {
        if (status != OrderStatus.DRAFT) {
            error("Order already processed")
        }
        status = OrderStatus.PLACED
        _events.add(OrderPlacedEvent(id, total))
    }

    fun cancel() {
        if (status != OrderStatus.PLACED) {
            error("Cannot cancel non-placed order")
        }
        status = OrderStatus.CANCELLED
        _events.add(OrderCancelledEvent(id))
    }

    fun clearEvents() = _events.clear()
}