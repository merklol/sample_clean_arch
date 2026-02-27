package com.madfrog.sample_clean_arch.application.events

import com.madfrog.sample_clean_arch.domain.common.DomainEvent

// Not sure if it is a part of application layer...
class SimpleEventDispatcher(private val handlers: List<EventHandler<*>>) : EventDispatcher {
    override fun dispatch(events: List<DomainEvent>) {
        events.forEach { event ->
            val handler = handlers.find { event::class.isInstance(it) }
            @Suppress("UNCHECKED_CAST")
            (handler as? EventHandler<DomainEvent>)?.handle(event)
        }
    }
}