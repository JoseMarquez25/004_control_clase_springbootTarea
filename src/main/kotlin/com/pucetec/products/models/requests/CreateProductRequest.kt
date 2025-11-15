package com.pucetec.products.models.requests


data class CreateProductRequest(
    val name: String,
    val price: Double,
    val stock: Int,
    val description: String? = null
)