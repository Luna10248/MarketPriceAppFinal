package com.example.marketpriceappfinal.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductPrice(
    @SerialName("id")
    val id: String? = null, // UUID from Supabase
    @SerialName("product_name")
    val productName: String,
    @SerialName("price")
    val price: Double,
    @SerialName("currency")
    val currency: String,
    @SerialName("shop_name")
    val shopName: String,
    @SerialName("location")
    val location: String,
    @SerialName("image_url")
    val imageUrl: String? = null,
    @SerialName("weight")
    val weight: String? = null,
    @SerialName("expiration_date")
    val expirationDate: String? = null,
    @SerialName("created_at")
    val createdAt: String? = null
)
