package com.pucetec.products.services


import com.pucetec.products.exceptions.handlers.StockOutOfRangeException
import com.pucetec.products.models.entities.Product
import com.pucetec.products.models.requests.CreateProductRequest
import com.pucetec.products.models.requests.UpdateProductRequest
import com.pucetec.products.repositories.ProductRepository
import org.springframework.stereotype.Service


@Service
class ProductService(private val productRepository: ProductRepository) {


    fun findAll(): List<Product> = productRepository.findAll()


    fun findById(id: Long): Product = productRepository.findById(id)
        .orElseThrow { NoSuchElementException("Product not found with id $id") }


    fun create(request: CreateProductRequest): Product {
        if (request.stock < 0) throw StockOutOfRangeException("Stock cannot be negative")
        val product = Product(
            name = request.name,
            price = request.price,
            stock = request.stock,
            description = request.description
        )
        return productRepository.save(product)
    }


    fun update(id: Long, request: UpdateProductRequest): Product {
        val product = findById(id)


        request.stock?.let {
            if (it < 0) throw StockOutOfRangeException("Stock cannot be negative")
            product.stock = it
        }


        request.name?.let { product.name = it }
        request.price?.let { product.price = it }
        request.description?.let { product.description = it }


        return productRepository.save(product)
    }


    fun delete(id: Long) {
        val product = findById(id)
        productRepository.delete(product)
    }
}