package com.pucetec.products.models.responses


import com.pucetec.products.models.entities.Product


data class ProductResponse(
    val id: Long?,
    val name: String,
    val price: Double,
    val stock: Int,
    val description: String?
) {
    companion object {
        fun fromEntity(product: Product): ProductResponse = ProductResponse(
            id = product.id,
            name = product.name,
            price = product.price,
            stock = product.stock,
            description = product.description
        )
    }
}