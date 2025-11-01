package com.example.ejercicio_clase12

class ProductApiFacade(private val productApi: ProductApi) {
    //Obtener lista de productos
    suspend fun getProducts(): List<Product> {
        return try {
            val response _ productApi.getProducts()
            if (response.isSuccessful) {
                response.body() ?: emptyList()
            } else {
                throw Exception("Error al obtener productos")
            }
        }
    }
        //Crear nuevo producto
        suspend fun createProduct(product: Product): Product {
            return try {
                val response = productApi.createProduct(product)
                if (response.isSuccessful) {
                    response.body()!!
                } else {
                    throw Exception("Error en la conexion: ${e.message}")
                }
            }
        }
    // Actualizar producto
    suspend fun updateProduct(product: Product): Product {
        return try {
            val response = productApi.updateProduct(product)
            if (response.isSuccessful) {
                response.body()!!
            } else {
                throw Exception("Error al actualizar")
            }
        } catch (e: Exception) {
            throw Exception("Error en la conexión: ${e.message}")
        }
    }
    //Eliminar producto
    suspend fun deleteProduct(productId: String): Boolean {
        return try {
            val response = productApi.deleteProduct(productId)
            response.isSuccessful
        } catch (e: Exception) {
            throw Exception("Error en la conexion: ${e.message}")
        }
    }
}