package com.pucetec.products.exceptions.handlers


import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice


@RestControllerAdvice
class GlobalExceptionHandler {


    @ExceptionHandler(StockOutOfRangeException::class)
    fun handleStockException(ex: StockOutOfRangeException): ResponseEntity<Map<String, String>> {
        val body = mapOf("error" to ex.message!!)
        return ResponseEntity(body, HttpStatus.BAD_REQUEST)
    }


    @ExceptionHandler(Exception::class)
    fun handleGeneralException(ex: Exception): ResponseEntity<Map<String, String>> {
        val body = mapOf("error" to (ex.message ?: "Unexpected error"))
        return ResponseEntity(body, HttpStatus.INTERNAL_SERVER_ERROR)
    }
}