package com.madfrog.sample_clean_arch.application.events

import com.madfrog.sample_clean_arch.domain.common.DomainEvent

interface EventDispatcher {
    fun dispatch(events: List<DomainEvent>)
}