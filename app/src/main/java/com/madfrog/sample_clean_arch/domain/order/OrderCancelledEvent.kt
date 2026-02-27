package com.madfrog.sample_clean_arch.domain.order

import com.madfrog.sample_clean_arch.domain.common.DomainEvent

data class OrderCancelledEvent(val orderId: OrderId) : DomainEvent