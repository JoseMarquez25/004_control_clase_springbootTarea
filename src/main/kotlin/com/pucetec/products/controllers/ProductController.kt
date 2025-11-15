package com.pucetec.products.controllers


import com.pucetec.products.models.requests.CreateProductRequest
import com.pucetec.products.models.requests.UpdateProductRequest
import com.pucetec.products.models.responses.ProductResponse
import com.pucetec.products.services.ProductService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*


@RestController
@RequestMapping("/api/products")
class ProductController(
    private val productService: ProductService
) {


    @GetMapping
    fun getAll(): List<ProductResponse> = productService.findAll().map { ProductResponse.fromEntity(it) }


    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ProductResponse = ProductResponse.fromEntity(productService.findById(id))


    @PostMapping
    fun create(@RequestBody request: CreateProductRequest): ProductResponse =
        ProductResponse.fromEntity(productService.create(request))


    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody request: UpdateProductRequest): ProductResponse =
        ProductResponse.fromEntity(productService.update(id, request))


    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        productService.delete(id)
        return ResponseEntity.noContent().build()
    }
}