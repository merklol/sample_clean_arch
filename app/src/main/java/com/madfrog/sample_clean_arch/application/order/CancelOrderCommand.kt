package com.madfrog.sample_clean_arch.application.order

import com.madfrog.sample_clean_arch.domain.order.OrderId

data class CancelOrderCommand(val orderId: OrderId)