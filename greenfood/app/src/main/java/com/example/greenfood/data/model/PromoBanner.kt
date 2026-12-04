package com.example.greenfood.data.model

data class PromoBanner(
    val id: String,
    val title: String,
    val description: String,
    val code: String,
    val discountText: String,
    val emoji: String,
    val backgroundColorHex: Long
)

data class RestaurantAd(
    val id: String,
    val name: String,
    val tagline: String,
    val rating: Double,
    val deliveryTime: String,
    val promoBadge: String,
    val emoji: String,
    val backgroundColorHex: Long
)
