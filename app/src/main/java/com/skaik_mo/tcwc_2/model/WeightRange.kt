package com.skaik_mo.tcwc_2.model

data class WeightRange(
    val minKg: Int,
    val maxKg: Int
) {
    override fun toString(): String = "${minKg}kg → ${maxKg}kg"
}