package com.madfrog.sample_clean_arch.application.order

import com.madfrog.sample_clean_arch.domain.common.Money

data class PlaceOrderCommand(val items: List<String>, val total: Money)