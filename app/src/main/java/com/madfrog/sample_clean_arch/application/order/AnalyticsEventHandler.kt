package com.madfrog.sample_clean_arch.application.order

import android.util.Log
import com.madfrog.sample_clean_arch.application.events.EventHandler
import com.madfrog.sample_clean_arch.domain.order.OrderPlacedEvent

class AnalyticsEventHandler : EventHandler<OrderPlacedEvent> {
    override fun handle(event: OrderPlacedEvent) {
        Log.e("App Event", "Order ${event.orderId} placed with total ${event.total}")
    }
}