package com.madfrog.sample_clean_arch.domain.common

@JvmInline
value class Money(val value: Double) {
    operator fun plus(other: Money) = Money(this.value + other.value)
}
