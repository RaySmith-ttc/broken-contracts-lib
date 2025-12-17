package com.example.lib

import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.ExperimentalExtendedContracts
import kotlin.contracts.contract

@OptIn(ExperimentalContracts::class, ExperimentalExtendedContracts::class)
fun <T> Boolean?.andIfNotNull(value: T?, expression: (T) -> Boolean): Boolean? {
    contract {
        (value != null) implies returnsNotNull()
        (value != null) holdsIn expression
    }

    return if (this != null && value != null) {
        this && expression(value)
    } else if (value != null) {
        expression(value)
    } else {
        this
    }
}

val foo = 0

object Test