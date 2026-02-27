package com.madfrog.sample_clean_arch.domain.order

import com.madfrog.sample_clean_arch.domain.common.DomainEvent
import com.madfrog.sample_clean_arch.domain.common.Money

data class OrderPlacedEvent(val orderId: OrderId, val total: Money) : DomainEvent