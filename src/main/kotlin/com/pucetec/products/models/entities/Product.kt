package com.pucetec.products.models.entities


import jakarta.persistence.*


@Entity
@Table(name = "products")
data class Product(
    @Column(nullable = false)
    var name: String,


    @Column(nullable = false)
    var price: Double,


    @Column(nullable = false)
    var stock: Int,


    @Column(nullable = true)
    var description: String? = null
) : BaseEntity()