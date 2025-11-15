package com.pucetec.products.models.requests


data class UpdateProductRequest(
    val name: String?,
    val price: Double?,
    val stock: Int?,
    val description: String?
)